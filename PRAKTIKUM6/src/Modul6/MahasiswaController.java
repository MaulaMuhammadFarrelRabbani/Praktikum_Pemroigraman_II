package Modul6;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MahasiswaController {
    private MahasiswaView view;
    private ObservableList<Mahasiswa> data;

    public MahasiswaController(MahasiswaView view) {
        this.view = view;
        this.data = FXCollections.observableArrayList();

        loadData();
        this.view.getTableView().setItems(data);
    }

    private void loadData() {
        data.add(new Mahasiswa(1, "Farrel", "251081"));
        data.add(new Mahasiswa(2, "John", "251082"));
        data.add(new Mahasiswa(3, "Jane", "251083"));
        data.add(new Mahasiswa(4, "Jono", "251084"));
        data.add(new Mahasiswa(5, "Agus", "251085"));
        data.add(new Mahasiswa(6, "Rizki", "251086"));
        data.add(new Mahasiswa(7, "Aurora", "251087"));
        data.add(new Mahasiswa(8, "Luthfi", "251087"));
        data.add(new Mahasiswa(9, "Tristan", "251088"));
        data.add(new Mahasiswa(10, "Nadya", "251089"));
    }

    public ObservableList<Mahasiswa> getData() {
        return data;
    }
}