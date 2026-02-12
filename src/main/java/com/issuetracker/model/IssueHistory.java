package com.issuetracker.model;

import java.time.LocalDateTime;

public class IssueHistory {
    private Long historyId;
    private Long issueId;
    private String action;
    private String oldValue;
    private String newValue;
    private Long performedBy;
    private LocalDateTime performedAt;

    public IssueHistory() {}

    public IssueHistory(Long historyId, Long issueId, String action,
                        String oldValue, String newValue,
                        Long performedBy, LocalDateTime performedAt) {
        this.historyId = historyId;
        this.issueId = issueId;
        this.action = action;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.performedBy = performedBy;
        this.performedAt = performedAt;
    }

    public Long getHistoryId() {
        return historyId;
    }

    public void setHistoryId(Long historyId) {
        this.historyId = historyId;
    }

    public Long getIssueId() {
        return issueId;
    }

    public void setIssueId(Long issueId) {
        this.issueId = issueId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getOldValue() {
        return oldValue;
    }

    public void setOldValue(String oldValue) {
        this.oldValue = oldValue;
    }

    public String getNewValue() {
        return newValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    public Long getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(Long performedBy) {
        this.performedBy = performedBy;
    }

    public LocalDateTime getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(LocalDateTime performedAt) {
        this.performedAt = performedAt;
    }

    @Override
    public String toString() {
        return "IssueHistory{" +
                "historyId=" + historyId +
                ", issueId=" + issueId +
                ", action='" + action + '\'' +
                ", oldValue='" + oldValue + '\'' +
                ", newValue='" + newValue + '\'' +
                ", performedBy=" + performedBy +
                ", performedAt=" + performedAt +
                '}';
    }
}
