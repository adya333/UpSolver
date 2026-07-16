package com.adyamishra.upsolverproject.service;

import com.adyamishra.upsolverproject.entity.Tags;
import com.adyamishra.upsolverproject.repository.TagsRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class TagsService {
    private final TagsRepository tagsRepository;

    public TagsService(TagsRepository tagsRepository)
    {
        this.tagsRepository = tagsRepository;
    }

    public Set<Tags> getOrCreateTags(Set<String> inputTags)
    {
        Set<Tags> result = new HashSet<>();

        for(String tag:inputTags)
        {
            String normalized = tag.trim().toLowerCase();

            // return true if the length is exactly 0
            if(normalized.isEmpty()) continue;

            Tags foundOrCreatedTag = tagsRepository.findByTagName(normalized)
                    .orElseGet(
                            ()->{
                                Tags created = new Tags();
                                created.setTagName(normalized);
                                return tagsRepository.save(created);
                            }

                    );

            result.add(foundOrCreatedTag);
        }
        return result;
    }
}
