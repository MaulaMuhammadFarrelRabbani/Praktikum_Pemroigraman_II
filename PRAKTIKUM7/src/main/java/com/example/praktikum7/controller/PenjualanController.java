package com.example.praktikum7.controller;

import com.example.praktikum7.model.Buku;
import com.example.praktikum7.model.Pelanggan;
import com.example.praktikum7.model.Penjualan;
import com.example.praktikum7.service.BukuService;
import com.example.praktikum7.service.PelangganService;
import com.example.praktikum7.service.PenjualanService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.time.LocalDate;

public class PenjualanController {
    @FXML
    private ComboBox<Pelanggan> cbPelanggan;
    @FXML
    private ComboBox<Buku> cbBuku;
    @FXML
    private TextField txtJumlah;
    @FXML
    private TextField txtTotalHarga;
    @FXML
    private DatePicker dpTanggal;
    @FXML
    private TableView<Penjualan> tablePenjualan;

    private final PenjualanService penjualanService = new PenjualanService();
    private final PelangganService pelangganService = new PelangganService();
    private final BukuService bukuService = new BukuService();

    private final ObservableList<Penjualan> listPenjualan = FXCollections.observableArrayList();
    private final ObservableList<Pelanggan> listPelanggan = FXCollections.observableArrayList();
    private final ObservableList<Buku> listBuku = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        tablePenjualan.setItems(listPenjualan);
        cbPelanggan.setItems(listPelanggan);
        cbBuku.setItems(listBuku);
        refreshData();

        tablePenjualan.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                for (Pelanggan p : listPelanggan) {
                    if (p.getPelangganId() == newVal.getPelangganId()) {
                        cbPelanggan.setValue(p);
                        break;
                    }
                }
                for (Buku b : listBuku) {
                    if (b.getBukuId() == newVal.getBukuId()) {
                        cbBuku.setValue(b);
                        break;
                    }
                }
                txtJumlah.setText(String.valueOf(newVal.getJumlah()));
                txtTotalHarga.setText(String.valueOf(newVal.getTotalHarga()));
                dpTanggal.setValue(newVal.getTanggal());
            }
        });
    }

    public void refreshData() {
        try {
            listPelanggan.setAll(pelangganService.getAllPelanggan());
            listBuku.setAll(bukuService.getAllBuku());
            listPenjualan.setAll(penjualanService.getAllPenjualan());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal memuat data penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void handleAdd() {
        Pelanggan pelanggan = cbPelanggan.getValue();
        Buku buku = cbBuku.getValue();
        LocalDate tanggal = dpTanggal.getValue();

        if (pelanggan == null || buku == null || tanggal == null) {
            showAlert("Validasi", "Pelanggan, buku, dan tanggal wajib dipilih.");
            return;
        }

        try {
            Penjualan penjualan = new Penjualan(
                    Integer.parseInt(txtJumlah.getText()),
                    Double.parseDouble(txtTotalHarga.getText()),
                    tanggal,
                    pelanggan.getPelangganId(),
                    buku.getBukuId()
            );
            penjualanService.addPenjualan(penjualan);
            clearForm();
            refreshData();
        } catch (NumberFormatException e) {
            showAlert("Validasi", "Jumlah dan total harga harus berupa angka.");
        } catch (IllegalArgumentException e) {
            showAlert("Validasi", e.getMessage());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal menambah penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void handleEdit() {
        Penjualan selected = tablePenjualan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Validasi", "Pilih data penjualan pada tabel terlebih dahulu.");
            return;
        }

        Pelanggan pelanggan = cbPelanggan.getValue();
        Buku buku = cbBuku.getValue();
        LocalDate tanggal = dpTanggal.getValue();

        if (pelanggan == null || buku == null || tanggal == null) {
            showAlert("Validasi", "Pelanggan, buku, dan tanggal wajib dipilih.");
            return;
        }

        try {
            selected.setJumlah(Integer.parseInt(txtJumlah.getText()));
            selected.setTotalHarga(Double.parseDouble(txtTotalHarga.getText()));
            selected.setTanggal(tanggal);
            selected.setPelangganId(pelanggan.getPelangganId());
            selected.setBukuId(buku.getBukuId());
            penjualanService.updatePenjualan(selected);
            clearForm();
            refreshData();
        } catch (NumberFormatException e) {
            showAlert("Validasi", "Jumlah dan total harga harus berupa angka.");
        } catch (IllegalArgumentException e) {
            showAlert("Validasi", e.getMessage());
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal memperbarui penjualan: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Penjualan selected = tablePenjualan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Validasi", "Pilih data penjualan pada tabel terlebih dahulu.");
            return;
        }

        try {
            penjualanService.deletePenjualan(selected.getPenjualanId());
            clearForm();
            refreshData();
        } catch (SQLException e) {
            showAlert("Kesalahan Database", "Gagal menghapus penjualan: " + e.getMessage());
        }
    }

    private void clearForm() {
        cbPelanggan.setValue(null);
        cbBuku.setValue(null);
        txtJumlah.clear();
        txtTotalHarga.clear();
        dpTanggal.setValue(null);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}