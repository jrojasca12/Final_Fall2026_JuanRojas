package application;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class BookingService {
	//coordinate 3 daos
	private final CustomerDao customerDao = new CustomerDao();
	private final VehicleDao vehicleDao = new VehicleDao();
	private final AppointmentDao appointmentDao = new AppointmentDao();

	public int book(Customer customer, Vehicle vehicle, Appointment appt) throws SQLException {
		try (Connection con = Database.getDBConnection()) {
			con.setAutoCommit(false);
			try {
				customerDao.save(con, customer);
				vehicleDao.save(con, vehicle);
				int id = appointmentDao.insert(con, appt);
				con.commit();
				return id;
			} catch (SQLException | RuntimeException e) {
				con.rollback();
				throw e;
			}
		}
	}

	public List<BookingRecord> listAll() throws SQLException {
		try (Connection con = Database.getDBConnection()) {
			return appointmentDao.findAll(con);
		}
	}

	public static String friendlyMessage(SQLException e) {
		String state = e.getSQLState() == null ? "" : e.getSQLState();
		return switch (e.getErrorCode()) {
		case 1045 -> "Database login failed. Check the user name/password in db.properties.";
		case 1049 -> "Database 'vehicle_service_db' does not exist. Run database/vehicle_service_db.sql first.";
		case 1146 -> "A required table is missing. Run database/vehicle_service_db.sql first.";
		case 1062 -> "This vehicle already has a booking for that date and time.";
		default -> state.startsWith("08")
				? "Cannot connect to the database. Is MySQL running? (" + e.getMessage() + ")"
				: "Database error: " + e.getMessage();
		};
	}
}
