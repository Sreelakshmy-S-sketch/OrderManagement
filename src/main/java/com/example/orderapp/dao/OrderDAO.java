package com.example.orderapp.dao;

import com.example.orderapp.model.Order;

import javax.naming.InitialContext;
import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class OrderDAO {
    private DataSource ds;

    public OrderDAO() throws Exception {
        try {
            InitialContext ctx = new InitialContext();
            // Liberty typically exposes JNDI names directly like jdbc/OrderDB
            ds = (DataSource) ctx.lookup("jdbc/OrderDB");
        } catch (Exception e) {
            // Fallback for local development: create a BasicDataSource
            BasicDataSource bds = new BasicDataSource();
            bds.setDriverClassName("org.postgresql.Driver");
            bds.setUrl("jdbc:postgresql://localhost:5432/orderdb");
            bds.setUsername("order_user");
            bds.setPassword("order_pass");
            bds.setMaxTotal(20);
            ds = bds;
        }
    }

    public int save(Order order) throws SQLException {
        String sql = "INSERT INTO orders (product_name, quantity, price) VALUES (?, ?, ?) RETURNING id";
        try (Connection conn = ds.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, order.getProductName());
            ps.setInt(2, order.getQuantity());
            ps.setBigDecimal(3, order.getPrice());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
                throw new SQLException("Failed to retrieve generated id");
            }
        }
    }

    public Order findById(int id) throws SQLException {
        String sql = "SELECT id, product_name, quantity, price, created_at FROM orders WHERE id = ?";
        try (Connection conn = ds.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Order o = mapRow(rs);
                    return o;
                }
                return null;
            }
        }
    }

    public List<Order> findAll() throws SQLException {
        String sql = "SELECT id, product_name, quantity, price, created_at FROM orders ORDER BY id DESC";
        List<Order> list = new ArrayList<>();
        try (Connection conn = ds.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    private Order mapRow(ResultSet rs) throws SQLException {
        Order o = new Order();
        o.setId(rs.getInt("id"));
        o.setProductName(rs.getString("product_name"));
        o.setQuantity(rs.getInt("quantity"));
        o.setPrice(rs.getBigDecimal("price"));
        Timestamp ts = rs.getTimestamp("created_at");
        if (ts != null) o.setCreatedAt(ts.toLocalDateTime());
        return o;
    }
}
