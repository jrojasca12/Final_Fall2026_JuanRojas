package application;

import javafx.scene.control.*;

public class Customer {
	private TextField idField = new TextField();
	private TextField nameField = new TextField();
	private TextField phoneField = new TextField();
	public Customer(TextField idField, TextField nameField, TextField phoneField) {
		this.idField = idField;
		this.nameField = nameField;
		this.phoneField = phoneField;
	}
	public TextField getIdField() {
		return idField;
	}
	public TextField getNameField() {
		return nameField;
	}
	public TextField getPhoneField() {
		return phoneField;
	}
	public void setIdField(TextField idField) {
		this.idField = idField;
	}
	public void setNameField(TextField nameField) {
		this.nameField = nameField;
	}
	public void setPhoneField(TextField phoneField) {
		this.phoneField = phoneField;
	}
	
	
}
