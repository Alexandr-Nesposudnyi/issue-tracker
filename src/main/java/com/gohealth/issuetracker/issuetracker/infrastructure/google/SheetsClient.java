package com.gohealth.issuetracker.issuetracker.infrastructure.google;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;

import java.io.FileInputStream;
import java.util.List;

public class SheetsClient {

    private static final JacksonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();
    private static final List<String> SCOPES = List.of(
            "https://www.googleapis.com/auth/spreadsheets"
    );

    private final GoogleSheetsProperties props;

    public SheetsClient(GoogleSheetsProperties props) {
        this.props = props;
    }

    public Sheets createSheetsService() {
        try {
            HttpTransport transport = GoogleNetHttpTransport.newTrustedTransport();

            GoogleCredentials credentials = GoogleCredentials
                    .fromStream(new FileInputStream(props.getCredentialsPath()))
                    .createScoped(SCOPES);

            HttpRequestInitializer initializer = new HttpCredentialsAdapter(credentials);

            return new Sheets.Builder(transport, JSON_FACTORY, initializer)
                    .setApplicationName("issue-tracker-cli")
                    .build();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to create Google Sheets client: " + e.getMessage(), e);
        }
    }
}