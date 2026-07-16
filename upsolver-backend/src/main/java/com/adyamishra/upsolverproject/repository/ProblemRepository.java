package com.adyamishra.upsolverproject.repository;

import com.adyamishra.upsolverproject.entity.Problem;
import com.adyamishra.upsolverproject.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProblemRepository extends JpaRepository<Problem, Long>, JpaSpecificationExecutor<Problem> {

    @Query("""
    SELECT DISTINCT p FROM Problem p
    JOIN p.tagSet t
    JOIN FETCH p.tagSet
    WHERE LOWER(t.tagName) IN :tags
""")
    List<Problem> findByTags(@Param("tags") List<String> tags);
    List<Problem> findByStatus(Status status);

    List<Problem> findByStatusAndPlatform(Status statusEnum, String platform);

    List<Problem> findByPlatform(String platform);
}
