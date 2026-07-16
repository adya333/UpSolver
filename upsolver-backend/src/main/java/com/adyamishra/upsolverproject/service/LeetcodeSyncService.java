/*Doing this de-clutter the ProblemService file*/

package com.adyamishra.upsolverproject.service;

import com.adyamishra.upsolverproject.client.LeetcodeClient;
import com.adyamishra.upsolverproject.dto.leetcode.ContestDTO;
import com.adyamishra.upsolverproject.dto.leetcode.ContestQuestionDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

@Service
@Getter
@Setter
@AllArgsConstructor
public class LeetcodeSyncService {

    LeetcodeClient leetcodeClient;
    ObjectMapper objectMapper;
    public ContestDTO syncGetLatestContest()
    {
        ContestDTO contestDTO = leetcodeClient.getLatestContest();
        return contestDTO;
    }

    public ArrayNode syncGetQuestionsofContest(ContestDTO contestDTO)
    {
        ArrayNode questionsofContest = leetcodeClient.getQuestionsOfContest(contestDTO);
        return questionsofContest;
    }

    public ArrayNode syncQuestionDetailsContest(ContestDTO contestDTO, ContestQuestionDTO contestQuestionDTO)
    {
        ArrayNode questionDetails = leetcodeClient.questionDetailsContest(contestDTO, contestQuestionDTO);
        return questionDetails;
    }

    public ArrayNode syncGetRecentACQuestions()
    {
        ArrayNode acceptedQuestions = leetcodeClient.getRecentACQuestions();
        return acceptedQuestions;
    }

    // Parameters: list of contestQuestions and list of recently accepted questions
    public ArrayNode unsolvedQuestionLists(ArrayNode questions, ArrayNode acQuestions)
    {
        ArrayNode unsolvedList = objectMapper.createArrayNode();
        for(JsonNode contestQuestionIterator:questions)
        {
            String contestQuestionsTitle = contestQuestionIterator.path("titleSlug").asText();
            int f=0;// not found
            for(JsonNode acQuestionsIterator:acQuestions)
            {
                String acQuestionTitle = acQuestionsIterator.path("titleSlug").asText();
                if(contestQuestionsTitle.equals(acQuestionTitle))
                {
                    //unsolvedList.add(contestQuestionIterator);
                    f=1;
                    break;
                }
            }
            if(f==0) // not found hence unsolves
                unsolvedList.add(contestQuestionIterator);
        }
        return unsolvedList;
    }

    public ArrayNode unsolvedQuestionsDetails(ArrayNode unsolvedLists, ArrayNode questionsDetails)
    {
        ArrayNode unsolvedDetails = objectMapper.createArrayNode();
        for(JsonNode it1:unsolvedLists)
        {
            for(JsonNode it2:questionsDetails)
            {
                String s1 = it1.path("titleSlug").asText();
                String s2 = it2.path("titleSlug").asText();

                if(s1.equals(s2))
                {
                    unsolvedDetails.add(it2);
                }
            }
        }
        return unsolvedDetails;
    }

    public List<ContestQuestionDTO> mappingOfUnsolvedQuestionsWithDetails(ArrayNode unsolvedDetails, ContestDTO contestDTO)
    {
      List<ContestQuestionDTO> contestQuestionDTOList = new ArrayList<>();
      for(JsonNode iterator:unsolvedDetails)
      {
          ContestQuestionDTO contestQuestionDTO = new ContestQuestionDTO();
          contestQuestionDTO.setId(iterator.path("questionFrontendId").asInt());
          contestQuestionDTO.setDifficulty(iterator.path("difficulty").asText());
          contestQuestionDTO.setTitleSlug(iterator.path("titleSlug").asText());
          contestQuestionDTO.setProblemName(iterator.path("title").asText());
          contestQuestionDTO.setContest(contestDTO.getTitle());
          contestQuestionDTO.setPlatform("LeetCode");
          contestQuestionDTO.setStatus("UNSOLVED");
         // contestQuestionDTO.setTags(iterator.path("topicTags").);
          contestQuestionDTOList.add(contestQuestionDTO);
      }

      return contestQuestionDTOList;
    }

}
