package com.institutionfinder.www.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table

public class Institutions {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column
	private String name;

	@Column
	private String address;

	@Column
	private boolean javaFullStack;

	@Column
	private double jfsAmount;

	@Column
	private boolean pythonFullStack;

	@Column
	private double pfsAmount;
	@Column
	private boolean dataScience;
 
	@Column
	private double dsAmount;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public boolean isJavaFullStack() {
		return javaFullStack;
	}

	public void setJavaFullStack(boolean javaFullStack) {
		this.javaFullStack = javaFullStack;
	}

	public double getJfsAmount() {
		return jfsAmount;
	}

	public void setJfsAmount(double jfsAmount) {
		this.jfsAmount = jfsAmount;
	}

	public boolean isPythonFullStack() {
		return pythonFullStack;
	}

	public void setPythonFullStack(boolean pythonFullStack) {
		this.pythonFullStack = pythonFullStack;
	}

	public double getPfsAmount() {
		return pfsAmount;
	}

	public void setPfsAmount(double pfsAmount) {
		this.pfsAmount = pfsAmount;
	}

	public boolean isDataScience() {
		return dataScience;
	}

	public void setDataScience(boolean dataScience) {
		this.dataScience = dataScience;
	}

	public double getDsAmount() {
		return dsAmount;
	}

	public void setDsAmount(double dsAmount) {
		this.dsAmount = dsAmount;
	}
	
}
