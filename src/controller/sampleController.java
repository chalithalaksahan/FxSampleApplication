package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;

import java.util.ArrayList;

public class sampleController {

    public TextField txtCustomerId;
    public TextField txtAddress;
    public TextField txtName;
    public TextField txtSalary;
    public TextField txtEmail;
    public TableView tblCustomerList;
    public TableColumn colId;
    public TableColumn colName;
    public TableColumn colEmail;
    public TableColumn colAddress;
    public TableColumn colSalary;

    ArrayList<Customer> customerArrayList = new ArrayList<>();

    public void btnClickMeOnAction(ActionEvent actionEvent) {
        String id = txtCustomerId.getText();
        String name = txtName.getText();
        String email = txtEmail.getText();
        String address = txtAddress.getText();
        double salary = Double.parseDouble(txtSalary.getText());

        Customer customer = new Customer(id,name,email,address,salary);

        customerArrayList.add(customer);

        System.out.println(customerArrayList);
        loadTable();
    }

    public void btnReloadOnAction(ActionEvent actionEvent) {
        loadTable();
    }

    private void loadTable(){
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        ObservableList<Customer> customerObservableList = FXCollections.observableArrayList();

        customerArrayList.forEach(customer -> {
            customerObservableList.add(customer);
        });

        tblCustomerList.setItems(customerObservableList);
    }
}
