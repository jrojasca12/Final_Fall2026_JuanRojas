package application;

import java.sql.SQLException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

import javafx.application.Platform;

public class BookServiceTask implements Runnable {

	private final Customer customer;
	private final Vehicle vehicle;
	private final Appointment appointment;
	private final IntConsumer onSuccess; 
	private final Consumer<String> onError;

	public BookServiceTask(Customer customer, Vehicle vehicle, Appointment appointment, IntConsumer onSuccess, Consumer<String> onError) {
		this.customer = customer;
		this.vehicle = vehicle;
		this.appointment = appointment;
		this.onSuccess = onSuccess;
		this.onError = onError;
	}

	@Override
	public void run() {
		try {
			int bookingId = new BookingService().book(customer, vehicle, appointment);
			Platform.runLater(() -> onSuccess.accept(bookingId));
		} catch (SQLException e) {
			String msg = BookingService.friendlyMessage(e);
			Platform.runLater(() -> onError.accept(msg));
		} catch (Exception e) { 
			String msg = "Unexpected error while saving: " + e.getMessage();
			Platform.runLater(() -> onError.accept(msg));
		}
	}
}
