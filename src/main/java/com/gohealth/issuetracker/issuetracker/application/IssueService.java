package com.gohealth.issuetracker.issuetracker.application;

import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;

import java.time.LocalDateTime;
import java.util.List;

public class IssueService {

    private final IssueRepository repository;
    private final IdGenerator idGenerator;

    public IssueService(IssueRepository repository, IdGenerator idGenerator) {
        this.repository = repository;
        this.idGenerator = idGenerator;
    }

    public Issue create(String description, String parentId) {
        if (description == null || description.isBlank()) {
            throw new ValidationException("description is required");
        }

        if (parentId != null && !parentId.isBlank() && !repository.existsById(parentId)) {
            throw new ValidationException("parent issue '" + parentId + "' does not exist");
        }

        String id = idGenerator.nextId();

        Issue issue = new Issue(
                id,
                description.trim(),
                (parentId == null || parentId.isBlank()) ? null : parentId.trim(),
                IssueStatus.OPEN,
                LocalDateTime.now(),
                null
        );
        return repository.save(issue);
    }

    public Issue updateStatus(String id, IssueStatus status) {
        if (id == null || id.isBlank()) {
            throw new ValidationException("id is required");
        }
        if (status == null) {
            throw new ValidationException("status is required");
        }

        Issue issue = repository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException(id));

        issue.updateStatus(status, LocalDateTime.now());
        return repository.save(issue);
    }

    public List<Issue> listByStatus(IssueStatus status) {
        if (status == null) {
            throw new ValidationException("status is required");
        }
        return repository.findByStatus(status);
    }
}