package application;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Set;

public final class Validator {

	public static final Set<String> SERVICES = Set.of("Oil Change", "Tire Service", "Brake Inspection",
			"General Maintenance");

	private Validator() {
	}

	public static String required(String value, String label) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(label + " is required.");
		}
		return value.trim();
	}

	public static String customerId(String raw) {
		String v = required(raw, "Customer ID");
		if (!v.matches("[A-Za-z0-9_-]{1,20}")) {
			throw new IllegalArgumentException(
					"Customer ID may only contain letters, digits, '-' or '_' (max 20 characters).");
		}
		return v;
	}

	public static String name(String raw) {
		String v = required(raw, "Customer name");
		if (v.length() > 100) {
			throw new IllegalArgumentException("Customer name is too long (max 100 characters).");
		}
		return v;
	}

	public static String phone(String raw) {
		String v = required(raw, "Phone number");
		long digits = v.chars().filter(Character::isDigit).count();
		if (!v.matches("\\+?[0-9][0-9 ()\\-]*") || digits < 7 || digits > 15 || v.length() > 20) {
			throw new IllegalArgumentException(
					"Invalid phone number. Use 7-15 digits; spaces, '-', '()' and a leading '+' are allowed.");
		}
		return v;
	}

	public static String registration(String raw) {
		String v = required(raw, "Vehicle registration number").toUpperCase();
		if (!v.matches("[A-Z0-9][A-Z0-9 \\-]{0,18}[A-Z0-9]") || v.length() < 2 || v.length() > 20) {
			throw new IllegalArgumentException(
					"Invalid registration number. Use 2-20 letters/digits (spaces and '-' allowed inside).");
		}
		return v;
	}

	public static String model(String raw) {
		String v = required(raw, "Vehicle make and model");
		if (v.length() > 100) {
			throw new IllegalArgumentException("Vehicle make and model is too long (max 100 characters).");
		}
		return v;
	}

	public static String service(String raw) {
		if (raw == null || !SERVICES.contains(raw)) {
			throw new IllegalArgumentException("Please select a service type.");
		}
		return raw;
	}

	public static LocalDate date(LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("Please choose a valid appointment date.");
		}
		if (date.isBefore(LocalDate.now())) {
			throw new IllegalArgumentException("Appointment date cannot be earlier than today.");
		}
		return date;
	}

//	Validates HH:mm and, for a booking today, that the time has not already passed. 
	public static String time(String raw, LocalDate date) {
		if (raw == null || raw.isBlank()) {
			throw new IllegalArgumentException("Please select an appointment time.");
		}
		LocalTime t;
		try {
			t = LocalTime.parse(raw.trim());
		} catch (DateTimeParseException e) {
			throw new IllegalArgumentException("Invalid appointment time. Use the format HH:mm (e.g. 09:00).");
		}
		if (date.equals(LocalDate.now()) && !t.isAfter(LocalTime.now())) {
			throw new IllegalArgumentException("That time has already passed today. Choose a later time.");
		}
		return t.toString();
	}
}
