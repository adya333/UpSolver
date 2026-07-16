package com.adyamishra.upsolverproject.controller;

import com.adyamishra.upsolverproject.client.LeetcodeClient;
import com.adyamishra.upsolverproject.dto.leetcode.ContestDTO;
import com.adyamishra.upsolverproject.dto.leetcode.ContestQuestionDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")
@RestController
@AllArgsConstructor
public class TestingLeetCode {

    public final LeetcodeClient leetcodeClient;
    public ObjectMapper objectMapper;

    @GetMapping("/test")
    public ArrayNode test()
    {
        System.out.println("INSIDE TEST ENDPOINT");
        ContestDTO contestDTO =  leetcodeClient.getLatestContest();
        ArrayNode questions = objectMapper.createArrayNode();
        if(contestDTO!= null)
         questions = leetcodeClient.getQuestionsOfContest(contestDTO);

        // Seeing the detailed response of the contest questions ** trial
        ContestQuestionDTO contestQuestionDTO = new ContestQuestionDTO();
        contestQuestionDTO.setTitleSlug(questions.get(0).path("titleSlug").asText());
         ArrayNode details = leetcodeClient.questionDetailsContest(contestDTO, contestQuestionDTO );

        return details;
    }
    @GetMapping("/acquestions")
    public ArrayNode test1()
    {
        ArrayNode acQuestions = leetcodeClient.getRecentACQuestions();
        return acQuestions;
    }
}
