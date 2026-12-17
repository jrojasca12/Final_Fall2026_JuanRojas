package application;

import java.sql.SQLException;
import java.util.List;
import java.util.function.Consumer;

import javafx.application.Platform;

/** Runnable that performs the database SELECT on a background thread. */
public class ViewBookingsTask implements Runnable {

	private final Consumer<List<BookingRecord>> onSuccess;
	private final Consumer<String> onError;

	public ViewBookingsTask(Consumer<List<BookingRecord>> onSuccess, Consumer<String> onError) {
		this.onSuccess = onSuccess;
		this.onError = onError;
	}

	@Override
	public void run() {
		try {
			List<BookingRecord> rows = new BookingService().listAll();
			Platform.runLater(() -> onSuccess.accept(rows));
		} catch (SQLException e) {
			String msg = BookingService.friendlyMessage(e);
			Platform.runLater(() -> onError.accept(msg));
		} catch (Exception e) {
			String msg = "Unexpected error while loading bookings: " + e.getMessage();
			Platform.runLater(() -> onError.accept(msg));
		}
	}
}
