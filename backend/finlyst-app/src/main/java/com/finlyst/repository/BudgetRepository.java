package com.finlyst.repository;

import com.finlyst.model.Budget;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class BudgetRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    public BudgetRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    private final RowMapper<Budget> budgetRowMapper = new RowMapper<Budget>() {
        @Override
        public Budget mapRow(ResultSet rs, int rowNum) throws SQLException {
            Budget budget = new Budget();
            budget.setId(rs.getLong("id"));
            budget.setUserId(rs.getLong("user_id"));
            budget.setCategory(rs.getString("category"));
            budget.setAmount(rs.getBigDecimal("amount"));
            budget.setMonthYear(rs.getString("month_year"));
            return budget;
        }
    };
    
    public void save(Budget budget) {
        String sql = "INSERT INTO budgets (user_id, category, amount, month_year) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, 
            budget.getUserId(),
            budget.getCategory(),
            budget.getAmount(),
            budget.getMonthYear()
        );
    }
    
    public List<Budget> findByUserId(Long userId) {
        String sql = "SELECT * FROM budgets WHERE user_id = ? ORDER BY month_year DESC";
        return jdbcTemplate.query(sql, budgetRowMapper, userId);
    }
    
    public void delete(Long id) {
        String sql = "DELETE FROM budgets WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}