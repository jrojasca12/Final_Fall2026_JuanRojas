package application;

import java.sql.Date;

public class Appointment {
	private java.sql.Date apptDate;
	private String apptTime;	//or COMBO BOX (no changes needed here)

	public Appointment(Date apptDate, String apptTime) {
		this.apptDate = apptDate;
		this.apptTime = apptTime;
	}

	public java.sql.Date getApptDate() {
		return apptDate;
	}

	public String getApptTime() {
		return apptTime;
	}

	public void setApptDate(java.sql.Date apptDate) {
		this.apptDate = apptDate;
	}

	public void setApptTime(String apptTime) {
		this.apptTime = apptTime;
	}
	
	
}
