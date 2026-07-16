package com.adyamishra.upsolverproject.repository;

import com.adyamishra.upsolverproject.entity.Tags;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface TagsRepository extends JpaRepository<Tags,Long> {
    Optional<Tags> findByTagName(String tagName);
}