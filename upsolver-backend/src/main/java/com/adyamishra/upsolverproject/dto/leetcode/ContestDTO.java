package com.adyamishra.upsolverproject.dto.leetcode;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContestDTO {
    private String title;

    private String titleSlug;

    private Long startTime;

    private Integer duration;
}
