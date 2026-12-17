package application;
	
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import javafx.application.Application;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;


public class Main extends Application {
	
	//customer fields
	final TextField idField = new TextField();
	final TextField nameField = new TextField();
	final TextField phoneField = new TextField();
	//vehicle fields
	final TextField registNoField = new TextField();
	final TextField modelField = new TextField();
	ComboBox<String> serviceField = new ComboBox<>();
	//appointment fields
	final DatePicker apptDateField = new DatePicker();
	ComboBox<String> apptTimeField = new ComboBox<>();
	//buttons
	Button submit = new Button("Book appointment");
	Button view = new Button("View bookings");
	//status
	Label status = new Label("");
//	        •	A status label to display success, validation, and error messages
	private final TableView<BookingRecord> table = new TableView<>();
//	•	A TableView (or equivalent records display) to show saved service bookings
	@Override
	public void start(Stage primaryStage) {
		try {
			serviceField.getItems().addAll(
					"Oil Change", "Tire Service", "Brake Inspection", "General Maintenance"
					);
			apptTimeField.getItems().addAll(
					"09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00"
					);
		    //buttons
	        submit.setOnAction(e -> submit());
	        view.setOnAction(e -> view());
	        HBox buttons = new HBox(10, submit, view);
	        buttons.setAlignment(Pos.CENTER_RIGHT);
		    
	        GridPane grid = new GridPane();
	        grid.setHgap(10);
	        grid.setVgap(10);
	        grid.setPadding(new Insets(20));
			
			addRow(grid,0,"Customer Id:",idField);
			addRow(grid,1,"Customer name:",nameField);
			addRow(grid,2,"Phone number:",phoneField);
			addRow(grid,3,"Vehicle registration number:",registNoField);
			addRow(grid,4,"Vehicle maker and model:",modelField);
			addRow(grid,5,"Service type:",serviceField);
			addRow(grid,6,"Appointment date:",apptDateField);
			addRow(grid,7,"Appointment time:",apptTimeField);
			
			grid.add(buttons, 0, 8);
			grid.add(status, 0, 9);
			
			buildTable();
			
			BorderPane root = new BorderPane();
//			root.getChildren().add(grid);
			root.setLeft(grid);
			root.setCenter(table);
			Scene scene = new Scene(root,400,400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.setTitle("Vehicle Service Booking System");
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	private void addRow(GridPane grid, int row, String text, javafx.scene.Node node) {
        grid.add(new Label(text), 0, row);
        grid.add(node, 1, row);
    }
	public void setStatus(String msg, boolean err) {
		status.setText(msg);
        status.setStyle(err ? "-fx-text-fill: #b00020;" : "-fx-text-fill: #167545;");
	}
	public void submit() {
		Customer customer;
		Vehicle vehicle;
		Appointment appointment;
		try {
			String customerId = Validator.customerId(idField.getText());
			String name = Validator.name(nameField.getText());
			String phone = Validator.phone(phoneField.getText());
			String regist = Validator.registration(registNoField.getText());
			String model = Validator.model(modelField.getText());
			String service = Validator.service(serviceField.getValue());
			LocalDate date = Validator.date(readDate());
			String time = Validator.time(apptTimeField.getValue(), date);

			customer = new Customer(customerId, name, phone);
			vehicle = new Vehicle(regist, model, customerId);
			appointment = new Appointment(regist, service, Date.valueOf(date), time);
		} catch (IllegalArgumentException ex) {
			setStatus(ex.getMessage(), true);
			return;
		} catch (RuntimeException ex) {
			setStatus("Unexpected error while reading the form: " + ex.getMessage(), true);
			return;
		}

		setBusy(true);
		setStatus("Saving booking...", false);
		Thread worker = new Thread(new BookServiceTask(customer, vehicle, appointment, bookingId -> {
			setStatus("Booking #" + bookingId + " saved successfully.", false);
			setBusy(false);
		}, message -> {
			setStatus(message, true);
			setBusy(false);
		}), "book-service-thread");
		worker.setDaemon(true);
		worker.start(); //start(), never run()
//		setStatus("Success()!!!",false);
	}
	
	public void view() {
		setBusy(true);
		setStatus("Loading bookings...", false);
		Thread worker = new Thread(new ViewBookingsTask(rows -> table.setItems(FXCollections.observableArrayList(rows)), message -> {
			setStatus(message, true);
			setBusy(false);
		}), "view-bookings-thread");
		worker.setDaemon(true);
		worker.start();
//		setStatus("Check  error!!!",true);
	}
	
	private void buildTable() {
//		table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
//		table.setPlaceholder(new Label("No bookings loaded. Click \"View Bookings\"."));

		TableColumn<BookingRecord, String> colId = new TableColumn<>("ID");
		colId.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.valueOf(c.getValue().bookingId())));

		TableColumn<BookingRecord, String> colCustomerId = new TableColumn<>("Customer ID");
		colCustomerId.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().customerId()));

		TableColumn<BookingRecord, String> colName = new TableColumn<>("Customer");
		colName.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().customerName()));

		TableColumn<BookingRecord, String> colPhone = new TableColumn<>("Phone");
		colPhone.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().phoneNumber()));

		TableColumn<BookingRecord, String> colRegist = new TableColumn<>("Registration");
		colRegist.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().registration()));

		TableColumn<BookingRecord, String> colModel = new TableColumn<>("Vehicle");
		colModel.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().vehicleModel()));

		TableColumn<BookingRecord, String> colService = new TableColumn<>("Service");
		colService.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().serviceType()));

		TableColumn<BookingRecord, String> colDate = new TableColumn<>("Date");
		colDate.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().appointmentDate()));

		TableColumn<BookingRecord, String> colTime = new TableColumn<>("Time");
		colTime.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().appointmentTime()));

		table.getColumns().addAll(colId, colCustomerId, colName, colPhone, colRegist, colModel, colService, colDate, colTime);
	}
	private void setBusy(boolean busy) {
		submit.setDisable(busy);
		view.setDisable(busy);
	}
	private LocalDate readDate() {
		try {
			String text = apptDateField.getEditor().getText();
			if (text == null || text.isBlank()) {
				return null;
			}
			return apptDateField.getConverter().fromString(text);
		} catch (RuntimeException e) {
			return null;
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
