package com.gohealth.issuetracker.issuetracker.cli;

import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.application.IssueFacade;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.util.UUID;

@Component
@Command(name = "create", description = "Create a new issue")
public class CreateIssueCommand implements Runnable {

    private final IssueFacade facade;

    public CreateIssueCommand(IssueFacade facade) {
        this.facade = facade;
    }

    @Option(names = "--description", required = true, description = "Issue description")
    private String description;

    @Option(names = "--parent", required = false, description = "Parent issue id (optional)")
    private String parentId;

    @Override
    public void run() {

        String id = "AD-" + UUID.randomUUID().toString().substring(0, 8);

        Issue created = facade.createIssue(description, parentId);
        System.out.println("Created: " + created.getId());

        System.out.println("Created: " + created.getId());
    }
}
