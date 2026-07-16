package com.adyamishra.upsolverproject.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "problem")
public class Problem {

    @Column(nullable = false, unique = true)
    String problemCode;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long problemId;

    @NotBlank
    String problemName;
    String contest;
    String platform;
    String difficulty;
    @Enumerated(EnumType.STRING)
    Status status;

    /*
    * when user sends in the payload the tags are going to be a list of strings containing the tag name
    * it will throw an error for tagset cuz it expects a set of tags object.
    * So through this field, set of strings we can it the input
    * process it in the problem service layer by calling the agservice methos that convert the set of strings
    * to set of Tags object
    * After which we set the tagset value to the returned value, to ensure consistent type handling.
    * it is marked as @Transient because: we dont want to create any field in the database for this strings set. it is used just for the
    * input processing purpose.*/
    @Transient
    Set<String> tags;

    @JsonProperty("tagsResponse")
    public List<String> getTagNames() {
        return tagSet.stream()
                .map(Tags::getTagName)
                .toList();
    }

    String url;
    String notes;

    /*
    * JsonIgnore cuz we don't want to see the whole tags set in the response output at all and avoiod serialization and deserialization.*/

    @ManyToMany
    @JoinTable(name="problem_tag",
     joinColumns = @JoinColumn(name = "problemId"),
     inverseJoinColumns = @JoinColumn(name = "tagId")
    )
    @JsonIgnore
    Set<Tags> tagSet = new HashSet<>();
}
