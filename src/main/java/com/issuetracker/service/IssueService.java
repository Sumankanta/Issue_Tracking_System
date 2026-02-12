package com.issuetracker.service;

import com.issuetracker.enums.IssueStatus;
import com.issuetracker.enums.Priority;
import com.issuetracker.model.Issue;

import java.util.List;

public interface IssueService {
    Issue createIssue(String title, String description,
                      Priority priority, Long createdBy, Long assignedTo);
    Issue assignIssue(Long issueId, Long userId);
    Issue updateStatus(Long issueId, IssueStatus newStatus, Long performedBy);
    Issue updateDescription(Long issueId, String description, Long performedBy);
    Issue updateTitle(Long issueId, String title, Long performedBy);
    Issue closeIssue(Long issueId, Long performedBy);
    Issue getIssueById(Long id);
    List<Issue> getAllIssues();
    List<Issue> filterIssuesByStatus(IssueStatus status);
    List<Issue> filterIssuesByUser(Long userId);
}
