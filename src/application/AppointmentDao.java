package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDao {

	private static final String INSERT = "INSERT INTO appointment (vehicle_registration, service_type, appointment_date, appointment_time) VALUES (?, ?, ?, ?)";

	private static final String SELECT_ALL = "SELECT a.booking_id, c.customer_id, c.customer_name, c.phone_number, v.vehicle_registration, v.vehicle_model, a.service_type, a.appointment_date, a.appointment_time "
			+ "FROM appointment a JOIN vehicle v ON v.vehicle_registration = a.vehicle_registration JOIN customer c ON c.customer_id = v.customer_id "
			+ "ORDER BY a.appointment_date, a.appointment_time, a.booking_id";

	/** Inserts the appointment and returns the auto-generated booking_id. */
	public int insert(Connection con, Appointment appt) throws SQLException {
		try (PreparedStatement ps = con.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, appt.getRegistNumber());
			ps.setString(2, appt.getService());
			ps.setDate(3, appt.getApptDate());
			ps.setString(4, appt.getApptTime());
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				if (keys.next()) {
					appt.setBookingId(keys.getInt(1));
				}
			}
			return appt.getBookingId();
		}
	}

	/** Returns every booking joined with its vehicle and customer. */
	public List<BookingRecord> findAll(Connection con) throws SQLException {
		List<BookingRecord> list = new ArrayList<>();
		try (PreparedStatement ps = con.prepareStatement(SELECT_ALL); ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				list.add(new BookingRecord(rs.getInt("booking_id"), rs.getString("customer_id"),
						rs.getString("customer_name"), rs.getString("phone_number"),
						rs.getString("vehicle_registration"), rs.getString("vehicle_model"),
						rs.getString("service_type"), rs.getDate("appointment_date").toString(),
						rs.getString("appointment_time")));
			}
		}
		return list;
	}
}
