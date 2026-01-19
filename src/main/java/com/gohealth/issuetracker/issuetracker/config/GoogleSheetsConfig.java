package com.gohealth.issuetracker.issuetracker.config;
import com.gohealth.issuetracker.issuetracker.application.IssueRepository;
import com.gohealth.issuetracker.issuetracker.infrastructure.google.GoogleSheetsIssueRepository;
import com.gohealth.issuetracker.issuetracker.infrastructure.google.GoogleSheetsProperties;
import com.gohealth.issuetracker.issuetracker.infrastructure.google.GoogleSheetsIdGenerator;
import com.gohealth.issuetracker.issuetracker.infrastructure.google.SheetsClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Profile("google")
@Configuration
public class GoogleSheetsConfig {

    @Bean
    public SheetsClient sheetsClient(GoogleSheetsProperties props) {
        return new SheetsClient(props);
    }

    @Bean
    public com.google.api.services.sheets.v4.Sheets sheets(SheetsClient sheetsClient) {
        return sheetsClient.createSheetsService();
    }

    @Bean
    public IssueRepository issueRepository(com.google.api.services.sheets.v4.Sheets sheets, GoogleSheetsProperties props) {
        return new GoogleSheetsIssueRepository(sheets, props);
    }

    @Bean
    public com.gohealth.issuetracker.issuetracker.application.IdGenerator idGenerator(
            com.google.api.services.sheets.v4.Sheets sheets,
            GoogleSheetsProperties props
    ) {
        return new GoogleSheetsIdGenerator(sheets, props);
    }
}