package com.gohealth.issuetracker.issuetracker.config;

import com.gohealth.issuetracker.issuetracker.cli.IssueTrackerCli;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import picocli.CommandLine;
import picocli.spring.PicocliSpringFactory;

@Configuration
public class PicocliConfig {

    @Bean
    public CommandLine commandLine(IssueTrackerCli rootCommand, ApplicationContext applicationContext) {
        CommandLine.IFactory factory = new PicocliSpringFactory(applicationContext);
        return new CommandLine(rootCommand, factory);
    }
}