package com.gohealth.issuetracker.issuetracker.cli;

import org.springframework.stereotype.Component;
import picocli.CommandLine.Command;

@Component
@Command(
        name = "issue-tracker",
        mixinStandardHelpOptions = true,
        description = "CLI tool for tracking incidents",
        subcommands = {ListIssuesCommand.class, CreateIssueCommand.class, DemoCommand.class, UpdateStatusCommand.class}

)
public class IssueTrackerCli {
}