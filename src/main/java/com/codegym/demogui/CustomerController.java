package com.codegym.demogui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import java.sql.*;

public class CustomerController {

    @FXML
    private TableView<Customer> tableCustomer;
    @FXML
    private TableColumn<Customer, Integer> colId;
    @FXML
    private TableColumn<Customer, String> colFirstName;
    @FXML
    private TableColumn<Customer, String> colLastName;
    @FXML
    private TableColumn<Customer, String> colBirthDate;

    private ObservableList<Customer> customerList = FXCollections.observableArrayList();

    // Hàm này tự động chạy khi giao diện được nạp
    public void initialize() {
        // Ánh xạ cột với thuộc tính trong Model
        colId.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
        colFirstName.setCellValueFactory(cellData -> cellData.getValue().firstNameProperty());
        colLastName.setCellValueFactory(cellData -> cellData.getValue().lastNameProperty());
        colBirthDate.setCellValueFactory(cellData -> cellData.getValue().birthDateProperty());

        loadDataFromDatabase();
    }

    private void loadDataFromDatabase() {
        customerList.clear();
        String query = "SELECT * FROM customer";
        DatabaseConnection db = new DatabaseConnection();

        try (Connection conn = db.connect();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(query)) {

            while (rs.next()) {
                customerList.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("birthDate")
                ));
            }
            tableCustomer.setItems(customerList);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}