package com.finlyst.repository;

import com.finlyst.model.FinancialGoal;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class FinancialGoalRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    public FinancialGoalRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    private final RowMapper<FinancialGoal> goalRowMapper = new RowMapper<FinancialGoal>() {
        @Override
        public FinancialGoal mapRow(ResultSet rs, int rowNum) throws SQLException {
            FinancialGoal goal = new FinancialGoal();
            goal.setId(rs.getLong("id"));
            goal.setUserId(rs.getLong("user_id"));
            goal.setGoalName(rs.getString("goal_name"));
            goal.setGoalAmount(rs.getBigDecimal("goal_amount"));
            goal.setCurrentAmount(rs.getBigDecimal("current_amount"));
            goal.setTargetDate(rs.getDate("target_date").toLocalDate());
            return goal;
        }
    };
    
    public void save(FinancialGoal goal) {
        String sql = "INSERT INTO financial_goals (user_id, goal_name, goal_amount, current_amount, target_date) " +
                    "VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, 
            goal.getUserId(),
            goal.getGoalName(),
            goal.getGoalAmount(),
            goal.getCurrentAmount(),
            goal.getTargetDate()
        );
    }
    
    public List<FinancialGoal> findByUserId(Long userId) {
        String sql = "SELECT * FROM financial_goals WHERE user_id = ? ORDER BY target_date ASC";
        return jdbcTemplate.query(sql, goalRowMapper, userId);
    }
    
    public void updateCurrentAmount(Long id, java.math.BigDecimal currentAmount) {
        String sql = "UPDATE financial_goals SET current_amount = ? WHERE id = ?";
        jdbcTemplate.update(sql, currentAmount, id);
    }
    
    public void delete(Long id) {
        String sql = "DELETE FROM financial_goals WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}