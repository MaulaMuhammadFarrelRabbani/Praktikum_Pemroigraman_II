package com.example.praktikum7.controller;

import com.example.praktikum7.model.Pelanggan;
import com.example.praktikum7.service.PelangganService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class PelangganController {
    @FXML
    private TextField txtNama;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtTelepon;
    @FXML
    private TableView<Pelanggan> tablePelanggan;

    private final PelangganService pelangganService = new PelangganService();
    private final ObservableList<Pelanggan> listPelanggan = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        tablePelanggan.setItems(listPelanggan);
        loadData();

        tablePelanggan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                txtNama.setText(newVal.getNama());
                txtEmail.setText(newVal.getEmail());
                txtTelepon.setText(newVal.getTelepon());
            }
        });
    }

    private void loadData() {
        try {
            listPelanggan.setAll(pelangganService.getAllPelanggan());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal memuat data pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void handleAdd() {
        try {
            Pelanggan pelanggan = new Pelanggan(
                    txtNama.getText(),
                    txtEmail.getText(),
                    txtTelepon.getText()
            );
            pelangganService.addPelanggan(pelanggan);
            clearForm();
            loadData();
        } catch (IllegalArgumentException e) {
            showAlert("Validasi", e.getMessage());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal menambah pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void handleEdit() {
        Pelanggan selected = tablePelanggan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Validasi", "Pilih data pelanggan pada tabel terlebih dahulu.");
            return;
        }

        try {
            selected.setNama(txtNama.getText());
            selected.setEmail(txtEmail.getText());
            selected.setTelepon(txtTelepon.getText());
            pelangganService.updatePelanggan(selected);
            clearForm();
            loadData();
        } catch (IllegalArgumentException e) {
            showAlert("Validasi", e.getMessage());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal memperbarui pelanggan: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Pelanggan selected = tablePelanggan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Validasi", "Pilih data pelanggan pada tabel terlebih dahulu.");
            return;
        }

        try {
            pelangganService.deletePelanggan(selected.getPelangganId());
            clearForm();
            loadData();
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal menghapus pelanggan: " + e.getMessage());
        }
    }

    private void clearForm() {
        txtNama.clear();
        txtEmail.clear();
        txtTelepon.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}