package com.adyamishra.upsolverproject.controller;

import com.adyamishra.upsolverproject.dto.ProblemFilterDTO;
import com.adyamishra.upsolverproject.dto.ProblemPatch;
import com.adyamishra.upsolverproject.entity.Problem;
import com.adyamishra.upsolverproject.entity.Status;
import com.adyamishra.upsolverproject.repository.ProblemRepository;
import com.adyamishra.upsolverproject.service.ProblemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/problem")
public class ProblemController {
    private final ProblemRepository problemRepository;
    private final ProblemService problemService;


    public ProblemController(ProblemRepository problemRepository, ProblemService problemService)
    {
        this.problemRepository=problemRepository;
        this.problemService = problemService;

    }

    @PostMapping
    public ResponseEntity<List<Problem>> createProblem()
    {
        List<Problem> problem1 = problemService.createProblem();
        return new ResponseEntity<>(problem1, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Problem>> getAllProblems(@RequestParam(required = false) String problemName,
                                                        @RequestParam(required = false) Status status,
                                                        @RequestParam(required = false) String platform,
                                                        @RequestParam(required = false) String difficulty,
                                                        @RequestParam(required = false) String contest,
                                                        @RequestParam(required = false) List<String> tagsParam)
    {
        ProblemFilterDTO problemFilterDTO = new ProblemFilterDTO();

        problemFilterDTO.setProblemName(problemName);
        problemFilterDTO.setStatus(status);
        problemFilterDTO.setPlatform(platform);
        problemFilterDTO.setDifficulty(difficulty);
        problemFilterDTO.setContest(contest);
        Set<String> tags = new HashSet<>();
        if(tagsParam!=null) tags.addAll(tagsParam);
        problemFilterDTO.setTags(tags);

        List<Problem> problems = problemService.getAllProblems(problemFilterDTO);
        return new ResponseEntity<>(problems, HttpStatus.OK);
    }


    @PatchMapping("/{id}")
    public ResponseEntity<Problem> patchProblem(@PathVariable Long id, @RequestBody ProblemPatch problemPatch)
    {
        Problem patched = problemService.patchProblem(id, problemPatch);
        return new ResponseEntity<>(patched, HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteProblem(@PathVariable Long id)
    {
        problemService.deleteProblem(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
