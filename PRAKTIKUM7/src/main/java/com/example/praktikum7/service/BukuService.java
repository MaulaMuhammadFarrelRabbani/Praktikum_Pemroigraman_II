package com.example.praktikum7.service;

import com.example.praktikum7.dao.BukuDAO;
import com.example.praktikum7.model.Buku;

import java.sql.SQLException;
import java.util.List;

public class BukuService {
    private final BukuDAO bukuDAO = new BukuDAO();

    public List<Buku> getAllBuku() throws SQLException {
        return bukuDAO.getAll();
    }

    public void addBuku(Buku buku) throws SQLException {
        validateBuku(buku);
        bukuDAO.insert(buku);
    }

    public void updateBuku(Buku buku) throws SQLException {
        validateBuku(buku);
        bukuDAO.update(buku);
    }

    public void deleteBuku(int bukuId) throws SQLException {
        bukuDAO.delete(bukuId);
    }

    private void validateBuku(Buku buku) {
        if (buku.getJudul() == null || buku.getJudul().trim().isEmpty() ||
                buku.getPenulis() == null || buku.getPenulis().trim().isEmpty()) {
            throw new IllegalArgumentException("Judul dan penulis buku wajib diisi.");
        }
        if (buku.getHarga() < 0 || buku.getStok() < 0) {
            throw new IllegalArgumentException("Harga dan stok tidak boleh bernilai negatif.");
        }
    }
}