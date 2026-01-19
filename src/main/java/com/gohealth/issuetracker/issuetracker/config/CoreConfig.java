package com.gohealth.issuetracker.issuetracker.config;
import com.gohealth.issuetracker.issuetracker.application.IdGenerator;
import com.gohealth.issuetracker.issuetracker.application.IssueFacade;
import com.gohealth.issuetracker.issuetracker.application.IssueRepository;
import com.gohealth.issuetracker.issuetracker.application.IssueService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CoreConfig {

    @Bean
    public IssueService issueService(IssueRepository issueRepository, IdGenerator idGenerator) {
        return new IssueService(issueRepository, idGenerator);
    }

    @Bean
    public IssueFacade issueFacade(IssueService issueService) {
        return new IssueFacade(issueService);
    }
}