package com.gohealth.issuetracker.issuetracker;
import com.gohealth.issuetracker.issuetracker.domain.Issue;
import com.gohealth.issuetracker.issuetracker.domain.IssueStatus;
import com.gohealth.issuetracker.issuetracker.application.*;
import com.gohealth.issuetracker.issuetracker.infrastructure.InMemoryIssueRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueServiceTest {

    private static class FixedIdGenerator implements IdGenerator {
        private final String id;
        private FixedIdGenerator(String id) { this.id = id; }
        @Override public String nextId() { return id; }
    }

    @Test
    void create_shouldCreateOpenIssueWithGeneratedIdAndTimestamps() {
        IssueRepository repo = new InMemoryIssueRepository();
        IdGenerator idGenerator = new FixedIdGenerator("AD-1");
        IssueService service = new IssueService(repo, idGenerator);

        Issue issue = service.create("Something is broken", null);

        assertEquals("AD-1", issue.getId());
        assertEquals("Something is broken", issue.getDescription());
        assertNull(issue.getParentId());
        assertEquals(IssueStatus.OPEN, issue.getStatus());
        assertNotNull(issue.getCreatedAt());
        assertNull(issue.getUpdatedAt());
    }

    @Test
    void create_shouldFailWhenDescriptionIsBlank() {
        IssueRepository repo = new InMemoryIssueRepository();
        IdGenerator idGenerator = new FixedIdGenerator("AD-1");
        IssueService service = new IssueService(repo, idGenerator);

        assertThrows(ValidationException.class, () -> service.create("   ", null));
    }

    @Test
    void create_shouldFailWhenParentDoesNotExist() {
        IssueRepository repo = new InMemoryIssueRepository();
        IdGenerator idGenerator = new FixedIdGenerator("AD-1");
        IssueService service = new IssueService(repo, idGenerator);

        assertThrows(ValidationException.class, () -> service.create("Child issue", "AD-999"));
    }

    @Test
    void updateStatus_shouldUpdateStatusAndSetUpdatedAt() {
        IssueRepository repo = new InMemoryIssueRepository();
        IssueService service = new IssueService(repo, new FixedIdGenerator("AD-1"));

        Issue created = service.create("Broken job", null);
        Issue updated = service.updateStatus(created.getId(), IssueStatus.IN_PROGRESS);

        assertEquals(IssueStatus.IN_PROGRESS, updated.getStatus());
        assertNotNull(updated.getUpdatedAt());
    }

    @Test
    void updateStatus_shouldThrowWhenIssueDoesNotExist() {
        IssueRepository repo = new InMemoryIssueRepository();
        IssueService service = new IssueService(repo, new FixedIdGenerator("AD-1"));

        assertThrows(IssueNotFoundException.class,
                () -> service.updateStatus("AD-999", IssueStatus.CLOSED));
    }
}
