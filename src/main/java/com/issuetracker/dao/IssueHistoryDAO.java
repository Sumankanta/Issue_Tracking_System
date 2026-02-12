package com.issuetracker.dao;

import com.issuetracker.model.IssueHistory;

import java.util.List;

public interface IssueHistoryDAO {
    IssueHistory addHistory(IssueHistory history);
    List<IssueHistory> getHistoryForIssue(Long issueId);
    List<IssueHistory> getAllHistory();
}
