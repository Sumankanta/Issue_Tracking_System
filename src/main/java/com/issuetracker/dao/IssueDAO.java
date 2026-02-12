package com.issuetracker.dao;

import com.issuetracker.model.Issue;

import java.util.List;
import java.util.Optional;

public interface IssueDAO {
    Issue createIssue(Issue issue);
    Optional<Issue> findIssueById(Long id);
    List<Issue> getIssuesByUser(Long userId);
    List<Issue> getAllIssues();
    boolean updateIssue(Issue issue);
    boolean deleteIssue(Long id);
}
