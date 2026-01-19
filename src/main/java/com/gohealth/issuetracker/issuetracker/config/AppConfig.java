package com.gohealth.issuetracker.issuetracker.config;

import com.gohealth.issuetracker.issuetracker.application.IdGenerator;
import com.gohealth.issuetracker.issuetracker.application.IssueRepository;
import com.gohealth.issuetracker.issuetracker.infrastructure.InMemoryIssueRepository;
import com.gohealth.issuetracker.issuetracker.infrastructure.SequentialIdGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("!google")
@Configuration
public class AppConfig {

    @Bean
    public IssueRepository issueRepository() {
        return new InMemoryIssueRepository();
    }

    @Bean
    public IdGenerator idGenerator() {
        return new SequentialIdGenerator();
    }
}
