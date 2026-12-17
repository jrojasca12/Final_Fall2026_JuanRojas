package application;

import javafx.scene.control.*;

public class Vehicle {
	private String registNumber;
	private String vmodel;
	private String customerId;

	public Vehicle(String registNumber, String vmodel, String customerId) {
		this.registNumber = registNumber;
		this.vmodel = vmodel;
		this.customerId = customerId;
	}

	public String getRegistNumber() {
		return registNumber;
	}

	public String getVmodel() {
		return vmodel;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setRegistNumber(String registNumber) {
		this.registNumber = registNumber;
	}

	public void setVmodel(String vmodel) {
		this.vmodel = vmodel;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	

}
