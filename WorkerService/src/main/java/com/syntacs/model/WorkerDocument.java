package com.syntacs.model;

import com.yourcompany.yourapp.enums.DocumentVerificationStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import java.sql.Timestamp;

@Entity
@Table(name = "worker_documents")
public class WorkerDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "worker_id", nullable = false)
    private Worker worker;

    @NotBlank
    @Size(max = 50)
    private String documentType;

    @Size(max = 100)
    private String documentNumber;

    @Enumerated(EnumType.STRING)
    private DocumentVerificationStatus verificationStatus = DocumentVerificationStatus.PENDING;

    private Long verifiedBy;

    private Timestamp verifiedAt;

    @Column(columnDefinition = "TEXT")
    private String rejectionReason;

    @CreationTimestamp
    private Timestamp createdAt;

    // Getters and Setters...
}