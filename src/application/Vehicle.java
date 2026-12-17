package application;

import javafx.scene.control.*;

public class Vehicle {
	private String registNumber;
	private String vmodel;
	private String service;
	
	public Vehicle(String registNumber, String vmodel, String service) {
		this.registNumber = registNumber;
		this.vmodel = vmodel;
		this.service = service;
	}
	
	public String getRegistNumber() {
		return registNumber;
	}
	public String getVmodel() {
		return vmodel;
	}
	public String getService() {
		return service;
	}
	public void setRegistNumber(String registNumber) {
		this.registNumber = registNumber;
	}
	public void setVmodel(String vmodel) {
		this.vmodel = vmodel;
	}
	public void setService(String service) {
		this.service = service;
	}

}
