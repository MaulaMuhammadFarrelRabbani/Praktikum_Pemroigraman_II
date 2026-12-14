package com.example.praktikum7.dao;

import com.example.praktikum7.model.Penjualan;
import com.example.praktikum7.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PenjualanDAO {

    public List<Penjualan> getAll() throws SQLException {
        List<Penjualan> list = new ArrayList<>();
        String sql = "SELECT * FROM penjualan";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Penjualan(
                        rs.getInt("penjualan_id"),
                        rs.getInt("jumlah"),
                        rs.getDouble("total_harga"),
                        rs.getDate("tanggal").toLocalDate(),
                        rs.getInt("pelanggan_id"),
                        rs.getInt("buku_id")
                ));
            }
        }
        return list;
    }

    public void insert(Penjualan penjualan) throws SQLException {
        String sql = "INSERT INTO penjualan (jumlah, total_harga, tanggal, pelanggan_id, buku_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, penjualan.getJumlah());
            pstmt.setDouble(2, penjualan.getTotalHarga());
            pstmt.setDate(3, Date.valueOf(penjualan.getTanggal()));
            pstmt.setInt(4, penjualan.getPelangganId());
            pstmt.setInt(5, penjualan.getBukuId());
            pstmt.executeUpdate();
        }
    }

    public void update(Penjualan penjualan) throws SQLException {
        String sql = "UPDATE penjualan SET jumlah = ?, total_harga = ?, tanggal = ?, pelanggan_id = ?, buku_id = ? WHERE penjualan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, penjualan.getJumlah());
            pstmt.setDouble(2, penjualan.getTotalHarga());
            pstmt.setDate(3, Date.valueOf(penjualan.getTanggal()));
            pstmt.setInt(4, penjualan.getPelangganId());
            pstmt.setInt(5, penjualan.getBukuId());
            pstmt.setInt(6, penjualan.getPenjualanId());
            pstmt.executeUpdate();
        }
    }

    public void delete(int penjualanId) throws SQLException {
        String sql = "DELETE FROM penjualan WHERE penjualan_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, penjualanId);
            pstmt.executeUpdate();
        }
    }
}