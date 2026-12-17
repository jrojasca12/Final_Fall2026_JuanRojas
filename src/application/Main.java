package application;
	
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;


public class Main extends Application {
	
	//status
	Label status = new Label("");
//	        •	A status label to display success, validation, and error messages
	private final TableView<Appointment> table = new TableView<>();
//	•	A TableView (or equivalent records display) to show saved service bookings
	@Override
	public void start(Stage primaryStage) {
		try {
			//customer fields
			final TextField idField = new TextField();
			final TextField nameField = new TextField();
			final TextField phoneField = new TextField();
			//vehicle fields
			final TextField registNoField = new TextField();
			final TextField modelField = new TextField();
			ComboBox<String> serviceField = new ComboBox<>();
		    serviceField.getItems().addAll(
		    		"Oil Change", "Tire Service", "Brake Inspection", "General Maintenance"
		    );
		    //appointment fields
		    final DatePicker apptDateField = new DatePicker();
		    ComboBox<String> apptTimeField = new ComboBox<>();
		    apptTimeField.getItems().addAll(
		    		"09:00", "10:00", "11:00", "12:00", "13:00", "14:00", "15:00", "16:00", "17:00"
		    );
		    //buttons
		    Button submit = new Button("Book appointment");
	        submit.setOnAction(e -> submit());
	        Button clear = new Button("View bookings");
	        clear.setOnAction(e -> view());
	        HBox buttons = new HBox(10, submit, clear);
	        buttons.setAlignment(Pos.CENTER_RIGHT);
		    
	        GridPane grid = new GridPane();
//	        grid.setAlignment(Pos.CENTER);
	        grid.setHgap(10);
	        grid.setVgap(10);
//	        grid.setPadding(new Insets(20,20,20,20));
			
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
			
			BorderPane root = new BorderPane();
//			root.getChildren().add(grid);
			root.setCenter(grid);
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
		
//		setStatus("Success()!!!",false);
	}
	public void view() {
//		setStatus("Check  error!!!",true);
	}
	public static void main(String[] args) {
		launch(args);
	}
}
