package com.gohealth.issuetracker.issuetracker.domain;

import java.time.LocalDateTime;

public class Issue {

    private final String id;
    private final String description;
    private final String parentId;
    private IssueStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Issue(
            String id,
            String description,
            String parentId,
            IssueStatus status,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.description = description;
        this.parentId = parentId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getParentId() {
        return parentId;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void updateStatus(IssueStatus newStatus, LocalDateTime updatedAt) {
        this.status = newStatus;
        this.updatedAt = updatedAt;
    }
}

