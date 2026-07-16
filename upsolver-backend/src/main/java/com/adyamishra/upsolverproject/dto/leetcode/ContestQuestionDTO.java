package com.adyamishra.upsolverproject.dto.leetcode;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@Getter
@Setter
public class ContestQuestionDTO {
    Integer id;
    String difficulty;
    String titleSlug; // problemEntity -> problemName
    String problemName;
    String contest; // problemEntity->contest
    String platform;
    String status;// problemEntity->platform
    Set<String> tags;
}

/* {
        "difficulty": "EASY",
        "id": 4332,
        "paidOnly": false,
        "questionFrontendId": "3959",
        "status": "TO_DO",
        "title": "Check Good Integer",
        "titleSlug": "check-good-integer",
        "topicTags": [],
        "score": 3,
        "questionNumber": 1,
        "__typename": "PanelQuestionNode"
    },*/