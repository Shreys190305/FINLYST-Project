package com.finlyst.repository;

import com.finlyst.model.Transaction;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class TransactionRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    public TransactionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    private final RowMapper<Transaction> transactionRowMapper = new RowMapper<Transaction>() {
        @Override
        public Transaction mapRow(ResultSet rs, int rowNum) throws SQLException {
            Transaction transaction = new Transaction();
            transaction.setId(rs.getLong("id"));
            transaction.setUserId(rs.getLong("user_id"));
            transaction.setAmount(rs.getBigDecimal("amount"));
            transaction.setDescription(rs.getString("description"));
            transaction.setCategory(rs.getString("category"));
            transaction.setType(rs.getString("type"));
            transaction.setPaymentType(rs.getString("payment_type"));
            transaction.setDate(rs.getDate("date").toLocalDate());
            return transaction;
        }
    };
    
    public void save(Transaction transaction) {
        String sql = "INSERT INTO transactions (user_id, amount, description, category, type, payment_type, date) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, 
            transaction.getUserId(),
            transaction.getAmount(),
            transaction.getDescription(),
            transaction.getCategory(),
            transaction.getType(),
            transaction.getPaymentType(),
            transaction.getDate()
        );
    }
    
    public List<Transaction> findByUserId(Long userId) {
        String sql = "SELECT * FROM transactions WHERE user_id = ? ORDER BY date DESC";
        return jdbcTemplate.query(sql, transactionRowMapper, userId);
    }
    
    public List<Transaction> findByUserIdAndType(Long userId, String type) {
        String sql = "SELECT * FROM transactions WHERE user_id = ? AND type = ? ORDER BY date DESC";
        return jdbcTemplate.query(sql, transactionRowMapper, userId, type);
    }
    
    public void delete(Long id) {
        String sql = "DELETE FROM transactions WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}