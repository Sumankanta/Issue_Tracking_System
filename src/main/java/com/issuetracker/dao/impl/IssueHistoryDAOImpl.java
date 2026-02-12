package com.issuetracker.dao.impl;

import com.issuetracker.dao.IssueHistoryDAO;
import com.issuetracker.model.IssueHistory;
import com.issuetracker.util.DBConnectionUtil;
import com.issuetracker.util.DateTimeUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IssueHistoryDAOImpl implements IssueHistoryDAO {

    @Override
    public IssueHistory addHistory(IssueHistory history) {
        String sql = "INSERT INTO issue_history(issue_id, action, old_value, new_value, " +
                "performed_by, performed_at) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setLong(1, history.getIssueId());
            ps.setString(2, history.getAction());
            ps.setString(3, history.getOldValue());
            ps.setString(4, history.getNewValue());
            ps.setLong(5, history.getPerformedBy());
            ps.setTimestamp(6, DateTimeUtil.toTimestamp(history.getPerformedAt()));

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    history.setHistoryId(rs.getLong(1));
                }
            }
            return history;
        } catch (SQLException e) {
            throw new RuntimeException("Error adding issue history", e);
        }
    }

    @Override
    public List<IssueHistory> getHistoryForIssue(Long issueId) {
        String sql = "SELECT * FROM issue_history WHERE issue_id = ?";
        List<IssueHistory> list = new ArrayList<>();
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, issueId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting history for issue", e);
        }
        return list;
    }

    @Override
    public List<IssueHistory> getAllHistory() {
        String sql = "SELECT * FROM issue_history";
        List<IssueHistory> list = new ArrayList<>();
        try (Connection conn = DBConnectionUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error getting all issue history", e);
        }
        return list;
    }

    private IssueHistory mapRow(ResultSet rs) throws SQLException {
        IssueHistory h = new IssueHistory();
        h.setHistoryId(rs.getLong("history_id"));
        h.setIssueId(rs.getLong("issue_id"));
        h.setAction(rs.getString("action"));
        h.setOldValue(rs.getString("old_value"));
        h.setNewValue(rs.getString("new_value"));
        h.setPerformedBy(rs.getLong("performed_by"));
        h.setPerformedAt(DateTimeUtil.fromTimestamp(rs.getTimestamp("performed_at")));
        return h;
    }
}
