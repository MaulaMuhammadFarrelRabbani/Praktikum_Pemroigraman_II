package com.example.praktikum7.dao;

import com.example.praktikum7.model.Pelanggan;
import com.example.praktikum7.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PelangganDAO {

    public List<Pelanggan> getAll() throws SQLException {
        List<Pelanggan> list = new ArrayList<>();
        String sql = "SELECT * FROM pelanggan";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Pelanggan(
                        rs.getInt("pelanggan_id"),
                        rs.getString("nama"),
                        rs.getString("email"),
                        rs.getString("telepon")
                ));
            }
        }
        return list;
    }

    public void insert(Pelanggan pelanggan) throws SQLException {
        String sql = "INSERT INTO pelanggan (nama, email, telepon) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pelanggan.getNama());
            pstmt.setString(2, pelanggan.getEmail());
            pstmt.setString(3, pelanggan.getTelepon());
            pstmt.executeUpdate();
        }
    }

    public void update(Pelanggan pelanggan) throws SQLException {
        String sql = "UPDATE pelanggan SET nama = ?, email = ?, telepon = ? WHERE pelanggan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, pelanggan.getNama());
            pstmt.setString(2, pelanggan.getEmail());
            pstmt.setString(3, pelanggan.getTelepon());
            pstmt.setInt(4, pelanggan.getPelangganId());
            pstmt.executeUpdate();
        }
    }

    public void delete(int pelangganId) throws SQLException {
        String sql = "DELETE FROM pelanggan WHERE pelanggan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, pelangganId);
            pstmt.executeUpdate();
        }
    }
}