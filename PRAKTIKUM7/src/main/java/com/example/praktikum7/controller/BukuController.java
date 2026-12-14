package com.example.praktikum7.controller;

import com.example.praktikum7.model.Buku;
import com.example.praktikum7.service.BukuService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class BukuController {
    @FXML
    private TextField txtJudul;
    @FXML
    private TextField txtPenulis;
    @FXML
    private TextField txtHarga;
    @FXML
    private TextField txtStok;
    @FXML
    private TableView<Buku> tableBuku;

    private final BukuService bukuService = new BukuService();
    private final ObservableList<Buku> listBuku = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        tableBuku.setItems(listBuku);
        loadData();

        tableBuku.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtJudul.setText(newVal.getJudul());
                txtPenulis.setText(newVal.getPenulis());
                txtHarga.setText(String.valueOf(newVal.getHarga()));
                txtStok.setText(String.valueOf(newVal.getStok()));
            }
        });
    }

    private void loadData() {
        try {
            listBuku.setAll(bukuService.getAllBuku());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal memuat data buku: " + e.getMessage());
        }
    }

    @FXML
    private void handleAdd() {
        try {
            Buku buku = new Buku(
                    txtJudul.getText(),
                    txtPenulis.getText(),
                    Double.parseDouble(txtHarga.getText()),
                    Integer.parseInt(txtStok.getText())
            );
            bukuService.addBuku(buku);
            clearForm();
            loadData();
        } catch (NumberFormatException e) {
            showAlert("Validasi", "Harga dan stok harus berupa angka.");
        } catch (IllegalArgumentException e) {
            showAlert("Validasi", e.getMessage());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal menambah buku: " + e.getMessage());
        }
    }

    @FXML
    private void handleEdit() {
        Buku selected = tableBuku.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Validasi", "Pilih data buku pada tabel terlebih dahulu.");
            return;
        }

        try {
            selected.setJudul(txtJudul.getText());
            selected.setPenulis(txtPenulis.getText());
            selected.setHarga(Double.parseDouble(txtHarga.getText()));
            selected.setStok(Integer.parseInt(txtStok.getText()));
            bukuService.updateBuku(selected);
            clearForm();
            loadData();
        } catch (NumberFormatException e) {
            showAlert("Validasi", "Harga dan stok harus berupa angka.");
        } catch (IllegalArgumentException e) {
            showAlert("Validasi", e.getMessage());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal memperbarui buku: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Buku selected = tableBuku.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Validasi", "Pilih data buku pada tabel terlebih dahulu.");
            return;
        }

        try {
            bukuService.deleteBuku(selected.getBukuId());
            clearForm();
            loadData();
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal menghapus buku: " + e.getMessage());
        }
    }

    private void clearForm() {
        txtJudul.clear();
        txtPenulis.clear();
        txtHarga.clear();
        txtStok.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}