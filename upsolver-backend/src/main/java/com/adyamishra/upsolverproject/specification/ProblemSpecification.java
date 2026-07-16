package com.adyamishra.upsolverproject.specification;

import com.adyamishra.upsolverproject.entity.Problem;
import com.adyamishra.upsolverproject.entity.Status;
import com.adyamishra.upsolverproject.entity.Tags;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.util.Set;

public class ProblemSpecification {
    public static Specification<Problem> likePlatform(String platform)
    {
        return (root, query, criteriaBuilder)->
                criteriaBuilder.like(root.get("platform"),"%"+platform+"%");
    }

    public static Specification<Problem> likeProblemName(String problemName)
    {
        return (root, query, criteriaBuilder)->
                criteriaBuilder.like(root.get("problemName"),"%"+problemName+"%");
    }

    public static Specification<Problem> equalStatus(Status status)
    {
        return (root, query, criteriaBuilder)->
                criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Problem> equalDifficulty(String difficulty)
    {
        return (root, query, criteriaBuilder)->
                criteriaBuilder.equal(root.get("difficulty"), difficulty);
    }

    public static Specification<Problem> likeContest(String contest)
    {
        return (root, query, criteriaBuilder)->
                criteriaBuilder.like(root.get("contest"),"%"+contest+"%");
    }
    public static Specification<Problem> hasTags(Set<String> tags)
    {
       return (root, query, criteriaBuilder)->
       {
           query.distinct(true);
           Join<Problem, Tags> tagsJoin = root.join("tagSet");
           return tagsJoin.get("tagName").in(tags);
       };
    }
}
