package com.gohealth.issuetracker.issuetracker.cli;


import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;
import com.gohealth.issuetracker.issuetracker.application.IssueFacade;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.List;

@Component
@Command(name = "list", description = "List issues by status")
public class ListIssuesCommand implements Runnable {

    private final IssueFacade facade;

    public ListIssuesCommand(IssueFacade facade) {
        this.facade = facade;
    }

    @Option(names = "--status", required = true, description = "OPEN, IN_PROGRESS, CLOSED")
    private IssueStatus status;

    @Override
    public void run() {
        List<Issue> issues = facade.listIssuesByStatus(status);

        if (issues.isEmpty()) {
            System.out.println("No issues with status " + status);
            return;
        }

        for (Issue issue : issues) {
            System.out.println(issue.getId() + " | " + issue.getStatus() + " | " + issue.getDescription());
        }
    }
}
