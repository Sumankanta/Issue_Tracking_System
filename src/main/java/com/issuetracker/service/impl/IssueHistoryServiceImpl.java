package com.issuetracker.service.impl;

import com.issuetracker.dao.IssueHistoryDAO;
import com.issuetracker.model.IssueHistory;
import com.issuetracker.service.IssueHistoryService;
import com.issuetracker.util.DateTimeUtil;

import java.util.List;

public class IssueHistoryServiceImpl implements IssueHistoryService {

    private final IssueHistoryDAO historyDAO;

    public IssueHistoryServiceImpl(IssueHistoryDAO historyDAO) {
        this.historyDAO = historyDAO;
    }

    @Override
    public IssueHistory logHistory(Long issueId, String action,
                                   String oldValue, String newValue, Long performedBy) {
        IssueHistory history = new IssueHistory();
        history.setIssueId(issueId);
        history.setAction(action);
        history.setOldValue(oldValue);
        history.setNewValue(newValue);
        history.setPerformedBy(performedBy);
        history.setPerformedAt(DateTimeUtil.now());
        return historyDAO.addHistory(history);
    }

    @Override
    public List<IssueHistory> getHistoryForIssue(Long issueId) {
        return historyDAO.getHistoryForIssue(issueId);
    }

    @Override
    public List<IssueHistory> getAllHistory() {
        return historyDAO.getAllHistory();
    }
}
