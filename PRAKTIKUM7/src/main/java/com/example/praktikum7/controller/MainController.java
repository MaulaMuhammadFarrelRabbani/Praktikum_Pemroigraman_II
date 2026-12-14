package com.example.praktikum7.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Tab;

public class MainController {
    @FXML
    private PenjualanController penjualanTabController;

    @FXML
    private Tab penjualanTabContainer;

    @FXML
    public void initialize() {
        penjualanTabContainer.setOnSelectionChanged(event -> {
            if (penjualanTabContainer.isSelected() && penjualanTabController != null) {
                penjualanTabController.refreshData();
            }
        });
    }
}