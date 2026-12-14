package com.example.praktikum7.service;

import com.example.praktikum7.dao.PenjualanDAO;
import com.example.praktikum7.model.Penjualan;

import java.sql.SQLException;
import java.util.List;

public class PenjualanService {
    private final PenjualanDAO penjualanDAO = new PenjualanDAO();

    public List<Penjualan> getAllPenjualan() throws SQLException {
        return penjualanDAO.getAll();
    }

    public void addPenjualan(Penjualan penjualan) throws SQLException {
        validatePenjualan(penjualan);
        penjualanDAO.insert(penjualan);
    }

    public void updatePenjualan(Penjualan penjualan) throws SQLException {
        validatePenjualan(penjualan);
        penjualanDAO.update(penjualan);
    }

    public void deletePenjualan(int penjualanId) throws SQLException {
        penjualanDAO.delete(penjualanId);
    }

    private void validatePenjualan(Penjualan penjualan) {
        if (penjualan.getPelangganId() <= 0 || penjualan.getBukuId() <= 0 || penjualan.getTanggal() == null) {
            throw new IllegalArgumentException("Pelanggan, buku, dan tanggal wajib dipilih.");
        }
        if (penjualan.getJumlah() <= 0 || penjualan.getTotalHarga() < 0) {
            throw new IllegalArgumentException("Jumlah pembelian harus lebih dari 0 dan total harga tidak boleh negatif.");
        }
    }
}