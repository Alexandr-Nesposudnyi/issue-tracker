package com.gohealth.issuetracker.issuetracker.application;

import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;

import java.util.List;
import java.util.Optional;

public interface IssueRepository {

    Issue save(Issue issue);

    Optional<Issue> findById(String id);

    List<Issue> findByStatus(IssueStatus status);

    boolean existsById(String id);
}
