package com.gohealth.issuetracker.issuetracker.infrastructure;

import com.gohealth.issuetracker.issuetracker.application.IssueRepository;
import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryIssueRepository implements IssueRepository {

    private final ConcurrentHashMap<String, Issue> storage = new ConcurrentHashMap<>();

    @Override
    public Issue save(Issue issue) {
        storage.put(issue.getId(), issue);
        return issue;
    }

    @Override
    public Optional<Issue> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Issue> findByStatus(IssueStatus status) {
        List<Issue> result = new ArrayList<>();
        for (Issue issue : storage.values()) {
            if (issue.getStatus() == status) {
                result.add(issue);
            }
        }
        result.sort(Comparator.comparing(Issue::getId));
        return result;
    }

    @Override
    public boolean existsById(String id) {
        return storage.containsKey(id);
    }
}