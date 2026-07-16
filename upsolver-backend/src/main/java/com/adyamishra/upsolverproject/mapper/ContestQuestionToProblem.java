package com.adyamishra.upsolverproject.mapper;

import com.adyamishra.upsolverproject.dto.leetcode.ContestQuestionDTO;
import com.adyamishra.upsolverproject.entity.Problem;
import com.adyamishra.upsolverproject.entity.Status;
import org.springframework.stereotype.Component;


@Component
public class ContestQuestionToProblem {

    public Problem questionToProblem(ContestQuestionDTO contestQuestionDTO)
    {
        Problem problem = new Problem();
        problem.setProblemCode(String.valueOf(contestQuestionDTO.getId()));
        problem.setProblemName(contestQuestionDTO.getProblemName());
        problem.setStatus(Status.valueOf(contestQuestionDTO.getStatus()));
        problem.setContest(contestQuestionDTO.getContest());
        problem.setPlatform(contestQuestionDTO.getPlatform());
        problem.setDifficulty(contestQuestionDTO.getDifficulty());

        String urll = "https://leetcode.com/problems/"+contestQuestionDTO.getTitleSlug();
        problem.setUrl(urll);

        return problem;
    }
}
