package com.example.praktikum7.service;

import com.example.praktikum7.dao.PelangganDAO;
import com.example.praktikum7.model.Pelanggan;

import java.sql.SQLException;
import java.util.List;

public class PelangganService {
    private final PelangganDAO pelangganDAO = new PelangganDAO();

    public List<Pelanggan> getAllPelanggan() throws SQLException {
        return pelangganDAO.getAll();
    }

    public void addPelanggan(Pelanggan pelanggan) throws SQLException {
        validatePelanggan(pelanggan);
        pelangganDAO.insert(pelanggan);
    }

    public void updatePelanggan(Pelanggan pelanggan) throws SQLException {
        validatePelanggan(pelanggan);
        pelangganDAO.update(pelanggan);
    }

    public void deletePelanggan(int pelangganId) throws SQLException {
        pelangganDAO.delete(pelangganId);
    }

    private void validatePelanggan(Pelanggan pelanggan) {
        if (pelanggan.getNama() == null || pelanggan.getNama().trim().isEmpty() ||
                pelanggan.getEmail() == null || pelanggan.getEmail().trim().isEmpty() ||
                pelanggan.getTelepon() == null || pelanggan.getTelepon().trim().isEmpty()) {
            throw new IllegalArgumentException("Semua kolom pelanggan wajib diisi.");
        }
    }
}