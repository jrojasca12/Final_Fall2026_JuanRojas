package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerDao {

	private static final String UPSERT = "INSERT INTO customer (customer_id, customer_name, phone_number) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE customer_name = VALUES(customer_name), phone_number = VALUES(phone_number)";

	public void save(Connection con, Customer customer) throws SQLException {
		try (PreparedStatement ps = con.prepareStatement(UPSERT)) {
			ps.setString(1, customer.getCustomerId());
			ps.setString(2, customer.getCustomerName());
			ps.setString(3, customer.getPhoneNumber());
			ps.executeUpdate();
		}
	}
}
