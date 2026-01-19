package com.gohealth.issuetracker.issuetracker.application;
import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;

import java.util.List;

public class IssueFacade {

    private final IssueService service;

    public IssueFacade(IssueService service) {
        this.service = service;
    }

    public Issue createIssue(String description, String parentId) {
        return service.create(description, parentId);
    }

    public Issue updateIssueStatus(String id, IssueStatus status) {
        return service.updateStatus(id, status);
    }

    public List<Issue> listIssuesByStatus(IssueStatus status) {
        return service.listByStatus(status);
    }
}
