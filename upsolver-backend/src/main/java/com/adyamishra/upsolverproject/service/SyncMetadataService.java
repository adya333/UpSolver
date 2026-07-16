package com.adyamishra.upsolverproject.service;

import com.adyamishra.upsolverproject.entity.SyncMetadata;
import com.adyamishra.upsolverproject.entity.SyncStatus;
import com.adyamishra.upsolverproject.repository.SyncMetadataRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@AllArgsConstructor
public class SyncMetadataService {

    //private SyncMetadata syncMetadata;
    private SyncMetadataRepository syncMetadataRepository;

    public SyncMetadata getSyncMetadata()
    {
        Optional<SyncMetadata> optionalMetadata = syncMetadataRepository.findFirstBy();

        if (optionalMetadata.isPresent()) {
            return optionalMetadata.get();
        }

        SyncMetadata metadata = new SyncMetadata();
        metadata.setStatus(SyncStatus.IDLE);
        metadata.setLastSuccessfullSync(null);
        metadata.setDuration(null);
        metadata.setErrorMsg(null);

        return syncMetadataRepository.save(metadata);
    }

    public void startSync()
    {
        SyncMetadata metadata = getSyncMetadata();
        metadata.setStatus(SyncStatus.RUNNING);
        metadata.setErrorMsg(null);

        syncMetadataRepository.save(metadata);
    }

    public void completeSync(Long duration)
    {
        SyncMetadata metadata = getSyncMetadata();
        metadata.setStatus(SyncStatus.SUCCESS);
        metadata.setLastSuccessfullSync(LocalDateTime.now());
        metadata.setDuration(duration);
        metadata.setErrorMsg(null);
       System.out.println(metadata);
        syncMetadataRepository.save(metadata);
    }

    public void failSync(String msg)
    {
        SyncMetadata metadata = getSyncMetadata();
        metadata.setErrorMsg(msg);
        metadata.setStatus(SyncStatus.FAILED);

        syncMetadataRepository.save(metadata);
    }

}
