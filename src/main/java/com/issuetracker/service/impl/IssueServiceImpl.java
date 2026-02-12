package com.issuetracker.service.impl;

import com.issuetracker.dao.IssueDAO;
import com.issuetracker.enums.IssueStatus;
import com.issuetracker.enums.Priority;
import com.issuetracker.exception.InvalidStatusTransitionException;
import com.issuetracker.exception.IssueNotFoundException;
import com.issuetracker.model.Issue;
import com.issuetracker.service.IssueHistoryService;
import com.issuetracker.service.IssueService;
import com.issuetracker.util.DateTimeUtil;
import com.issuetracker.util.Validator;

import java.util.List;
import java.util.stream.Collectors;

public class IssueServiceImpl implements IssueService {

    private final IssueDAO issueDAO;
    private final IssueHistoryService historyService;

    public IssueServiceImpl(IssueDAO issueDAO, IssueHistoryService historyService) {
        this.issueDAO = issueDAO;
        this.historyService = historyService;
    }

    @Override
    public Issue createIssue(String title, String description,
                             Priority priority, Long createdBy, Long assignedTo) {
        Validator.validateIssueFields(title, description);

        Issue issue = new Issue();
        issue.setTitle(title);
        issue.setDescription(description);
        issue.setPriority(priority);
        issue.setStatus(IssueStatus.OPEN);
        issue.setCreatedBy(createdBy);
        issue.setAssignedTo(assignedTo);
        issue.setCreatedAt(DateTimeUtil.now());
        issue.setUpdatedAt(DateTimeUtil.now());

        Issue saved = issueDAO.createIssue(issue);
        historyService.logHistory(saved.getIssueId(), "Issue Created", null,
                saved.getStatus().name(), createdBy);
        return saved;
    }

    @Override
    public Issue assignIssue(Long issueId, Long userId) {
        Issue issue = getIssueById(issueId);
        Long oldAssignee = issue.getAssignedTo();
        issue.setAssignedTo(userId);
        issue.setUpdatedAt(DateTimeUtil.now());
        issueDAO.updateIssue(issue);
        historyService.logHistory(issueId, "Assignee Updated",
                oldAssignee == null ? null : oldAssignee.toString(),
                userId.toString(), userId);
        return issue;
    }

    @Override
    public Issue updateStatus(Long issueId, IssueStatus newStatus, Long performedBy) {
        Issue issue = getIssueById(issueId);
        IssueStatus oldStatus = issue.getStatus();

        if (oldStatus == IssueStatus.CLOSED && newStatus != IssueStatus.CLOSED) {
            throw new InvalidStatusTransitionException("Cannot reopen a closed issue");
        }

        issue.setStatus(newStatus);
        issue.setUpdatedAt(DateTimeUtil.now());
        issueDAO.updateIssue(issue);

        historyService.logHistory(issueId, "Status Updated",
                oldStatus.name(), newStatus.name(), performedBy);
        return issue;
    }

    @Override
    public Issue updateDescription(Long issueId, String description, Long performedBy) {
        Issue issue = getIssueById(issueId);
        String old = issue.getDescription();
        issue.setDescription(description);
        issue.setUpdatedAt(DateTimeUtil.now());
        issueDAO.updateIssue(issue);
        historyService.logHistory(issueId, "Description Updated", old, description, performedBy);
        return issue;
    }

    @Override
    public Issue updateTitle(Long issueId, String title, Long performedBy) {
        Issue issue = getIssueById(issueId);
        String old = issue.getTitle();
        issue.setTitle(title);
        issue.setUpdatedAt(DateTimeUtil.now());
        issueDAO.updateIssue(issue);
        historyService.logHistory(issueId, "Title Updated", old, title, performedBy);
        return issue;
    }

    @Override
    public Issue closeIssue(Long issueId, Long performedBy) {
        return updateStatus(issueId, IssueStatus.CLOSED, performedBy);
    }

    @Override
    public Issue getIssueById(Long id) {
        return issueDAO.findIssueById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found: " + id));
    }

    @Override
    public List<Issue> getAllIssues() {
        return issueDAO.getAllIssues();
    }

    @Override
    public List<Issue> filterIssuesByStatus(IssueStatus status) {
        return issueDAO.getAllIssues().stream()
                .filter(i -> i.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public List<Issue> filterIssuesByUser(Long userId) {
        return issueDAO.getIssuesByUser(userId);
    }
}
