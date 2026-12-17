package application;

public record BookingRecord(int bookingId, String customerId, String customerName, String phoneNumber,String registration, String vehicleModel, 
		String serviceType, String appointmentDate,String appointmentTime) {}
