package com.issuetracker.service;

import com.issuetracker.model.IssueHistory;

import java.util.List;

public interface IssueHistoryService {
    IssueHistory logHistory(Long issueId, String action,
                            String oldValue, String newValue, Long performedBy);
    List<IssueHistory> getHistoryForIssue(Long issueId);
    List<IssueHistory> getAllHistory();
}
