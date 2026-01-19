package com.gohealth.issuetracker.issuetracker.cli;

import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;
import com.gohealth.issuetracker.issuetracker.application.IssueFacade;
import com.gohealth.issuetracker.issuetracker.application.IssueNotFoundException;
import com.gohealth.issuetracker.issuetracker.application.ValidationException;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Component
@Command(name = "update-status", description = "Update status of an existing issue")
public class UpdateStatusCommand implements Runnable {

    private final IssueFacade facade;

    public UpdateStatusCommand(IssueFacade facade) {
        this.facade = facade;
    }

    @Option(names = "--id", required = true, description = "Existing issue id (e.g. AD-1)")
    private String id;

    @Option(names = "--status", required = true, description = "OPEN, IN_PROGRESS, CLOSED")
    private IssueStatus status;

    @Override
    public void run() {
        try {
            Issue updated = facade.updateIssueStatus(id, status);
            System.out.println("Updated: " + updated.getId() + " -> " + updated.getStatus());
        } catch (ValidationException | IssueNotFoundException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
