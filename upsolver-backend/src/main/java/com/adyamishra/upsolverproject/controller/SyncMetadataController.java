package com.adyamishra.upsolverproject.controller;

import com.adyamishra.upsolverproject.entity.SyncMetadata;
import com.adyamishra.upsolverproject.service.SyncMetadataService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/sync")
@AllArgsConstructor
public class SyncMetadataController {

    SyncMetadataService syncMetadataService;
    @GetMapping
    public ResponseEntity<SyncMetadata> getLatestSyncDetails()
    {
        SyncMetadata latestSync = syncMetadataService.getSyncMetadata();
        System.out.println(latestSync);
        return new ResponseEntity<>(latestSync, HttpStatusCode.valueOf(200));
    }
}
