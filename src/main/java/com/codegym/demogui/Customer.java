package com.codegym.demogui;

import javafx.beans.property.*;

public class Customer {
    private final IntegerProperty id;
    private final StringProperty firstName;
    private final StringProperty lastName;
    private final StringProperty birthDate;

    public Customer(int id, String firstName, String lastName, String birthDate) {
        this.id = new SimpleIntegerProperty(id);
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.birthDate = new SimpleStringProperty(birthDate);
    }

    // Getter cho các Property (Bắt buộc để TableView nhận diện)
    public IntegerProperty idProperty() { return id; }
    public StringProperty firstNameProperty() { return firstName; }
    public StringProperty lastNameProperty() { return lastName; }
    public StringProperty birthDateProperty() { return birthDate; }
}