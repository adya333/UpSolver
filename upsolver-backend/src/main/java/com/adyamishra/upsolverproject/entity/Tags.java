package com.adyamishra.upsolverproject.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name="tags")
public class Tags {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long tagId;

    @Column(unique = true, nullable = false)
    String tagName;

    @ManyToMany(mappedBy = "tagSet")
    Set<Problem> problemSet = new HashSet<>();
}
