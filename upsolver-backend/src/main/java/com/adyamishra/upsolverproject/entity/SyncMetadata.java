package com.adyamishra.upsolverproject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="sync_metadata")
public class SyncMetadata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    LocalDateTime lastSuccessfullSync;

    @Column(name = "last_successful_sync")
    Long duration;

    @Column(columnDefinition = "TEXT")
    String errorMsg;

    @Enumerated(EnumType.STRING)
    private SyncStatus status;

}
