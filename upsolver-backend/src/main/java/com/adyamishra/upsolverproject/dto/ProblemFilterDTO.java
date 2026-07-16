package com.adyamishra.upsolverproject.dto;

import com.adyamishra.upsolverproject.entity.Status;
import lombok.*;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProblemFilterDTO {

    private String platform;
    private String problemName;
    private Status status;
    private Set<String> tags;
    private String contest;
    private String difficulty;
}
