package com.adyamishra.upsolverproject.dto;

import com.adyamishra.upsolverproject.entity.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProblemPatch {
    Status status;
    String notes;
}
