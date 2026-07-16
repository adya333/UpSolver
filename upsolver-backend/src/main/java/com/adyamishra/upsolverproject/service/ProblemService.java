package com.adyamishra.upsolverproject.service;

import com.adyamishra.upsolverproject.client.LeetcodeClient;
import com.adyamishra.upsolverproject.dto.ProblemFilterDTO;
import com.adyamishra.upsolverproject.dto.ProblemPatch;
import com.adyamishra.upsolverproject.dto.leetcode.ContestDTO;
import com.adyamishra.upsolverproject.dto.leetcode.ContestQuestionDTO;
import com.adyamishra.upsolverproject.entity.Problem;
import com.adyamishra.upsolverproject.entity.Status;
import com.adyamishra.upsolverproject.entity.Tags;
import com.adyamishra.upsolverproject.exception.ProblemNotFoundException;
import com.adyamishra.upsolverproject.mapper.ContestQuestionToProblem;
import com.adyamishra.upsolverproject.repository.ProblemRepository;
import com.adyamishra.upsolverproject.specification.ProblemSpecification;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ProblemService {

    private final ProblemRepository problemRepository;
    private final TagsService tagsService;
    public final LeetcodeClient leetcodeClient;
    public ObjectMapper objectMapper;
    public LeetcodeSyncService leetcodeSyncService;
    public ContestQuestionToProblem contestQuestionToProblem;
    public SyncMetadataService syncMetadataService;
    @Autowired
    public ProblemService(ProblemRepository problemRepository,
                          TagsService tagsService,
                          LeetcodeClient leetcodeClient,
                          ObjectMapper objectMapper,
                          LeetcodeSyncService leetcodeSyncService,
                          ContestQuestionToProblem contestQuestionToProblem,
                          SyncMetadataService syncMetadataService)
    {
        this.problemRepository=problemRepository;
        this.tagsService = tagsService;
        this.leetcodeClient=leetcodeClient;
        this.objectMapper=objectMapper;
        this.leetcodeSyncService=leetcodeSyncService;
        this.contestQuestionToProblem=contestQuestionToProblem;
        this.syncMetadataService=syncMetadataService;
    }

    /*So when the problem is getting created we have to call the tagservice method to add the tags etc.*/
    public List<Problem> createProblem()
    {
        syncMetadataService.startSync();
        long startTime = System.currentTimeMillis();

        try {
            /*This sections is where the application hits the leetcode api to fetch the necessary data*/

            // Get the latest contest in leetcode
            ContestDTO contestDTO = leetcodeSyncService.syncGetLatestContest();


            // Get the questions of the contest.
            ArrayNode questionsOfContest = leetcodeSyncService.syncGetQuestionsofContest(contestDTO);


            // get the questions details -> additional details
            ContestQuestionDTO first = new ContestQuestionDTO();
            first.setTitleSlug(questionsOfContest.get(0).path("titleSlug").asText());
            ArrayNode questionDetailsOfContest = leetcodeSyncService.syncQuestionDetailsContest(contestDTO, first);


            // Get the recently Accepted Questions
            ArrayNode recentlyAcceptedQuestions = leetcodeSyncService.syncGetRecentACQuestions();


            // Getting the list of unsolved questions
            ArrayNode unsolvedQuestionsList = leetcodeSyncService.unsolvedQuestionLists(questionsOfContest, recentlyAcceptedQuestions);


            //  Getting the further details of the unsolved questions
            ArrayNode unsolvedQuestionDetails = leetcodeSyncService.unsolvedQuestionsDetails(unsolvedQuestionsList, questionDetailsOfContest);


            // Converting the details of the unsolved questions into ContestQuestion DTO
            List<ContestQuestionDTO> unsolvedContestQuestionDTOList = leetcodeSyncService.mappingOfUnsolvedQuestionsWithDetails(unsolvedQuestionDetails, contestDTO);


            List<Problem> problemList = new ArrayList<>();
            for (ContestQuestionDTO dto : unsolvedContestQuestionDTOList) {
                Problem p = contestQuestionToProblem.questionToProblem(dto);
                problemList.add(p);
            }



            /*To curate the tags list for each problem we are taking in the list from the req body
             * feeding into the getOrCreateTags()
             * -> this makes sure we are creating any new tags into the tag table
             * -> getting the tags object for the said tags and then only creating the problem object into the repository.*/
//        Set<Tags> tags = tagsService.getOrCreateTags(problem.getTags());
//        problem.setTagSet(tags);


            List<Problem> savedProbelms =  problemRepository.saveAll(problemList);

            long duration = System.currentTimeMillis()-startTime;

            syncMetadataService.completeSync(duration);
            return savedProbelms;
        } catch (Exception ex) {
            syncMetadataService.failSync(ex.getClass().getSimpleName());
            throw ex;
        }

    }

    public List<Problem> getAllProblems(ProblemFilterDTO problemFilterDTO)
    {
        String platform = problemFilterDTO.getPlatform();
        String problemName = problemFilterDTO.getProblemName();
        Status status = problemFilterDTO.getStatus();
        String difficulty = problemFilterDTO.getDifficulty();
        String contest = problemFilterDTO.getContest();
        Set<String> tags = problemFilterDTO.getTags();
        Specification<Problem> spec = Specification.unrestricted();

        System.out.println("Difficulty: " + difficulty);
        System.out.println("Contest: " + contest);

        if(platform!=null)
        {
            spec = spec.and(ProblemSpecification.likePlatform(platform));
        }
        if(problemName!=null)
        {
            spec=spec.and(ProblemSpecification.likeProblemName(problemName));
        }
        if(status!=null)
        {
            spec=spec.and(ProblemSpecification.equalStatus(status));
        }
        if(tags!=null && !tags.isEmpty())
        {
            spec=spec.and(ProblemSpecification.hasTags(tags));
        }
        if(difficulty!=null)
        {
            spec=spec.and(ProblemSpecification.equalDifficulty(difficulty));
        }
        if(contest!=null)
        {
            spec=spec.and(ProblemSpecification.likeContest(contest));
        }


        return problemRepository.findAll(spec);
    }


    public Problem patchProblem(Long id, ProblemPatch problemPatch)
    {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(() ->
                        new ProblemNotFoundException("The problem with given ID doesn't exist"));

        if (problemPatch.getStatus() != null) {
            problem.setStatus(problemPatch.getStatus());
        }

        if (problemPatch.getNotes() != null) {
            problem.setNotes(problemPatch.getNotes());
        }

        return problemRepository.save(problem);
    }

    public void deleteProblem(Long id)
    {
        Problem problem = problemRepository.findById(id)
                .orElseThrow(()->new ProblemNotFoundException("Problem doesnt exists"));
        problemRepository.delete(problem);
    }

}
