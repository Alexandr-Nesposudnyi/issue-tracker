package com.gohealth.issuetracker.issuetracker.cli;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import picocli.CommandLine;

@Component
public class PicocliRunner implements CommandLineRunner {

    private final CommandLine commandLine;
    private final Environment environment;

    public PicocliRunner(CommandLine commandLine, Environment environment) {
        this.commandLine = commandLine;
        this.environment = environment;
    }

    @Override
    public void run(String... args) {
        int exitCode = commandLine.execute(args);

        boolean isTest = environment.acceptsProfiles("test");
        if (!isTest) {
            System.exit(exitCode);
        }
    }
}