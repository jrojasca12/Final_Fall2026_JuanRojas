package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VehicleDao {

	private static final String UPSERT = "INSERT INTO vehicle (vehicle_registration, customer_id, vehicle_model) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE customer_id = VALUES(customer_id), vehicle_model = VALUES(vehicle_model)";	
	public void save(Connection con, Vehicle vehicle) throws SQLException {
		try (PreparedStatement ps = con.prepareStatement(UPSERT)) {
			ps.setString(1, vehicle.getRegistNumber());
			ps.setString(2, vehicle.getCustomerId());
			ps.setString(3, vehicle.getVmodel());
			ps.executeUpdate();
		}
	}
}
