package com.gohealth.issuetracker.issuetracker.infrastructure.google;

import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;
import com.gohealth.issuetracker.issuetracker.application.IssueRepository;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.*;

import java.time.LocalDateTime;
import java.util.*;

public class GoogleSheetsIssueRepository implements IssueRepository {

    private static final List<String> HEADER = List.of(
            "ID", "Description", "Parent ID", "Status", "Created at", "Updated at"
    );

    private final Sheets sheets;
    private final GoogleSheetsProperties props;

    public GoogleSheetsIssueRepository(Sheets sheets, GoogleSheetsProperties props) {
        this.sheets = sheets;
        this.props = props;
        ensureHeader();
    }

    @Override
    public Issue save(Issue issue) {
        Optional<Integer> rowIndex = findRowIndexById(issue.getId());
        if (rowIndex.isPresent()) {
            updateRow(rowIndex.get(), issue);
        } else {
            appendRow(issue);
        }
        return issue;
    }

    @Override
    public Optional<Issue> findById(String id) {
        return findAll().stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Issue> findByStatus(IssueStatus status) {
        List<Issue> result = new ArrayList<>();
        for (Issue i : findAll()) {
            if (i.getStatus() == status) result.add(i);
        }
        result.sort(Comparator.comparing(Issue::getId));
        return result;
    }

    @Override
    public boolean existsById(String id) {
        return findRowIndexById(id).isPresent();
    }

    private String sheetName() {
        return props.getSheetName();
    }

    private String dataRange() {
        return sheetName() + "!A2:F";
    }

    private void ensureHeader() {
        try {
            String headerRange = sheetName() + "!A1:F1";
            ValueRange vr = sheets.spreadsheets().values()
                    .get(props.getSpreadsheetId(), headerRange)
                    .execute();

            List<List<Object>> values = vr.getValues();
            if (values == null || values.isEmpty() || values.get(0).isEmpty()) {
                ValueRange body = new ValueRange().setValues(List.of(new ArrayList<>(HEADER)));
                sheets.spreadsheets().values()
                        .update(props.getSpreadsheetId(), headerRange, body)
                        .setValueInputOption("RAW")
                        .execute();
                return;
            }

        } catch (Exception e) {
            throw new IllegalStateException("Failed to ensure header: " + e.getMessage(), e);
        }
    }

    private List<Issue> findAll() {
        try {
            ValueRange vr = sheets.spreadsheets().values()
                    .get(props.getSpreadsheetId(), dataRange())
                    .execute();

            List<List<Object>> rows = vr.getValues();
            if (rows == null) return List.of();

            List<Issue> issues = new ArrayList<>();
            for (List<Object> row : rows) {
                Issue issue = mapRow(row);
                if (issue != null) issues.add(issue);
            }
            return issues;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to read sheet: " + e.getMessage(), e);
        }
    }

    private Optional<Integer> findRowIndexById(String id) {
        try {
            ValueRange vr = sheets.spreadsheets().values()
                    .get(props.getSpreadsheetId(), dataRange())
                    .execute();

            List<List<Object>> rows = vr.getValues();
            if (rows == null) return Optional.empty();

            for (int i = 0; i < rows.size(); i++) {
                List<Object> row = rows.get(i);
                if (!row.isEmpty() && id.equals(String.valueOf(row.get(0)))) {
                    return Optional.of(i);
                }
            }
            return Optional.empty();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to search by id: " + e.getMessage(), e);
        }
    }

    private void appendRow(Issue issue) {
        try {
            ValueRange body = new ValueRange().setValues(List.of(toRow(issue)));
            AppendValuesResponse resp = sheets.spreadsheets().values()
                    .append(props.getSpreadsheetId(), sheetName() + "!A:F", body)
                    .setValueInputOption("RAW")
                    .setInsertDataOption("INSERT_ROWS")
                    .execute();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to append row: " + e.getMessage(), e);
        }
    }

    private void updateRow(int dataRowIndex, Issue issue) {
        try {
            int sheetRowNumber = 2 + dataRowIndex;
            String range = sheetName() + "!A" + sheetRowNumber + ":F" + sheetRowNumber;

            ValueRange body = new ValueRange().setValues(List.of(toRow(issue)));
            sheets.spreadsheets().values()
                    .update(props.getSpreadsheetId(), range, body)
                    .setValueInputOption("RAW")
                    .execute();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to update row: " + e.getMessage(), e);
        }
    }

    private List<Object> toRow(Issue issue) {
        return List.of(
                issue.getId(),
                issue.getDescription(),
                issue.getParentId() == null ? "" : issue.getParentId(),
                issue.getStatus().name(),
                issue.getCreatedAt() == null ? "" : issue.getCreatedAt().toString(),
                issue.getUpdatedAt() == null ? "" : issue.getUpdatedAt().toString()
        );
    }

    private Issue mapRow(List<Object> row) {
        String id = get(row, 0);
        if (id == null || id.isBlank()) return null;

        String description = get(row, 1);
        String parentId = blankToNull(get(row, 2));
        IssueStatus status = IssueStatus.valueOf(getOrDefault(row, 3, "OPEN"));
        LocalDateTime createdAt = parseDate(get(row, 4));
        LocalDateTime updatedAt = parseDate(get(row, 5));

        return new Issue(id, description, parentId, status, createdAt, updatedAt);
    }

    private String get(List<Object> row, int idx) {
        if (row.size() <= idx) return "";
        Object v = row.get(idx);
        return v == null ? "" : String.valueOf(v);
    }

    private String getOrDefault(List<Object> row, int idx, String def) {
        String v = get(row, idx);
        return (v == null || v.isBlank()) ? def : v;
    }

    private String blankToNull(String v) {
        return (v == null || v.isBlank()) ? null : v;
    }

    private LocalDateTime parseDate(String v) {
        if (v == null || v.isBlank()) return null;
        return LocalDateTime.parse(v);
    }
}