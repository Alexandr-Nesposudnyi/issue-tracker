package com.gohealth.issuetracker.issuetracker.cli;

import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;
import com.gohealth.issuetracker.issuetracker.application.IssueFacade;
import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;

@Component
@Command(name = "demo", description = "Run a demo scenario in one process")
public class DemoCommand implements Runnable {

    private final IssueFacade facade;

    public DemoCommand(IssueFacade facade) {
        this.facade = facade;
    }

    @Override
    public void run() {
        var a = facade.createIssue("Customer 360 job is not ingesting", null);
        var b = facade.createIssue("Databricks job fails on parsing DoB", a.getId());

        facade.updateIssueStatus(a.getId(), IssueStatus.CLOSED);

        System.out.println("OPEN:");
        facade.listIssuesByStatus(IssueStatus.OPEN)
                .forEach(i -> System.out.println("  " + i.getId() + " | " + i.getDescription()));

        System.out.println("CLOSED:");
        facade.listIssuesByStatus(IssueStatus.CLOSED)
                .forEach(i -> System.out.println("  " + i.getId() + " | " + i.getDescription()));
    }
}