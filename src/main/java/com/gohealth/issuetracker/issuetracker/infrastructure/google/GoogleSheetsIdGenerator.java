package com.gohealth.issuetracker.issuetracker.infrastructure.google;
import com.gohealth.issuetracker.issuetracker.application.IdGenerator;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.model.ValueRange;

import java.util.List;

public class GoogleSheetsIdGenerator implements IdGenerator {

    private final Sheets sheets;
    private final GoogleSheetsProperties props;

    public GoogleSheetsIdGenerator(Sheets sheets, GoogleSheetsProperties props) {
        this.sheets = sheets;
        this.props = props;
    }

    @Override
    public String nextId() {
        int next = readMaxAdNumber() + 1;
        return "AD-" + next;
    }

    private int readMaxAdNumber() {
        try {
            String range = props.getSheetName() + "!A2:A";
            ValueRange vr = sheets.spreadsheets().values()
                    .get(props.getSpreadsheetId(), range)
                    .execute();

            List<List<Object>> values = vr.getValues();
            if (values == null) return 0;

            int max = 0;
            for (List<Object> row : values) {
                if (row == null || row.isEmpty()) continue;
                String id = String.valueOf(row.get(0));
                int n = parseAdNumber(id);
                if (n > max) max = n;
            }
            return max;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to generate next ID: " + e.getMessage(), e);
        }
    }

    private int parseAdNumber(String id) {
        if (id == null) return 0;
        id = id.trim();
        if (!id.startsWith("AD-")) return 0;
        try {
            return Integer.parseInt(id.substring(3));
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }
}