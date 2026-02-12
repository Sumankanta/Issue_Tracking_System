package com.issuetracker.dao.impl;

import com.issuetracker.dao.IssueDAO;
import com.issuetracker.enums.IssueStatus;
import com.issuetracker.enums.Priority;
import com.issuetracker.model.Issue;
import com.issuetracker.util.DBConnectionUtil;
import com.issuetracker.util.DateTimeUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class IssueDAOImpl implements IssueDAO {

    @Override
    public Issue createIssue(Issue issue) {
        String sql = "INSERT INTO issues(title, description, status, priority, " +
                "created_by, assigned_to, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, issue.getTitle());
            ps.setString(2, issue.getDescription());
            ps.setString(3, issue.getStatus().name());
            ps.setString(4, issue.getPriority().name());
            ps.setLong(5, issue.getCreatedBy());
            if (issue.getAssignedTo() != null) {
                ps.setLong(6, issue.getAssignedTo());
            } else {
                ps.setNull(6, Types.BIGINT);
            }
            ps.setTimestamp(7, DateTimeUtil.toTimestamp(issue.getCreatedAt()));
            ps.setTimestamp(8, DateTimeUtil.toTimestamp(issue.getUpdatedAt()));

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    issue.setIssueId(rs.getLong(1));
                }
            }
            return issue;
        } catch (SQLException e) {
            throw new RuntimeException("Error creating issue", e);
        }
    }

    @Override
    public Optional<Issue> findIssueById(Long id) {
        String sql = "SELECT * FROM issues WHERE issue_id = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error finding issue by id", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Issue> getIssuesByUser(Long userId) {
        String sql = "SELECT * FROM issues WHERE created_by = ? OR assigned_to = ?";
        List<Issue> list = new ArrayList<>();
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, userId);
            ps.setLong(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting issues by user", e);
        }
        return list;
    }

    @Override
    public List<Issue> getAllIssues() {
        String sql = "SELECT * FROM issues";
        List<Issue> list = new ArrayList<>();
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting all issues", e);
        }
        return list;
    }

    @Override
    public boolean updateIssue(Issue issue) {
        String sql = "UPDATE issues SET title=?, description=?, status=?, priority=?, " +
                "created_by=?, assigned_to=?, created_at=?, updated_at=? WHERE issue_id=?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, issue.getTitle());
            ps.setString(2, issue.getDescription());
            ps.setString(3, issue.getStatus().name());
            ps.setString(4, issue.getPriority().name());
            ps.setLong(5, issue.getCreatedBy());
            if (issue.getAssignedTo() != null) {
                ps.setLong(6, issue.getAssignedTo());
            } else {
                ps.setNull(6, Types.BIGINT);
            }
            ps.setTimestamp(7, DateTimeUtil.toTimestamp(issue.getCreatedAt()));
            ps.setTimestamp(8, DateTimeUtil.toTimestamp(issue.getUpdatedAt()));
            ps.setLong(9, issue.getIssueId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error updating issue", e);
        }
    }

    @Override
    public boolean deleteIssue(Long id) {
        String sql = "DELETE FROM issues WHERE issue_id = ?";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting issue", e);
        }
    }

    private Issue mapRow(ResultSet rs) throws SQLException {
        Issue issue = new Issue();
        issue.setIssueId(rs.getLong("issue_id"));
        issue.setTitle(rs.getString("title"));
        issue.setDescription(rs.getString("description"));
        issue.setStatus(IssueStatus.valueOf(rs.getString("status")));
        issue.setPriority(Priority.valueOf(rs.getString("priority")));
        issue.setCreatedBy(rs.getLong("created_by"));
        long assigned = rs.getLong("assigned_to");
        issue.setAssignedTo(rs.wasNull() ? null : assigned);
        issue.setCreatedAt(DateTimeUtil.fromTimestamp(rs.getTimestamp("created_at")));
        issue.setUpdatedAt(DateTimeUtil.fromTimestamp(rs.getTimestamp("updated_at")));
        return issue;
    }
}
