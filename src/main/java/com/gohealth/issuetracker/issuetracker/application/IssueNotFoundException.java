package com.gohealth.issuetracker.issuetracker.application;

public class IssueNotFoundException extends RuntimeException {

    public IssueNotFoundException(String id) {
        super("Issue with id '" + id + "' not found");
    }
}
