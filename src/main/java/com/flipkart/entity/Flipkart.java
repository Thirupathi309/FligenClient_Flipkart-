
package com.flipkart.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Flipkart {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer itemListId;
	private String mobilesAndTablets;
	private String Electronics;
	private String homesAndFuniturer;
	private String Grocery;
	private String Toys;
	private String twoWheels;
	private String Automobiles;
	
	@CreationTimestamp
	@Column(name = "created_date", updatable = false)
	private LocalDateTime createdDate;

	@UpdateTimestamp
	@Column(name = "Updated_date", insertable = false)
	private LocalDateTime updatedDate;

	public Integer getItemListId() {
		return itemListId;
	}

	public void setItemListId(Integer itemListId) {
		this.itemListId = itemListId;
	}

	public String getMobilesAndTablets() {
		return mobilesAndTablets;
	}

	public void setMobilesAndTablets(String mobilesAndTablets) {
		this.mobilesAndTablets = mobilesAndTablets;
	}

	public String getElectronics() {
		return Electronics;
	}

	public void setElectronics(String electronics) {
		Electronics = electronics;
	}

	public String getHomesAndFuniturer() {
		return homesAndFuniturer;
	}

	public void setHomesAndFuniturer(String homesAndFuniturer) {
		this.homesAndFuniturer = homesAndFuniturer;
	}

	public String getGrocery() {
		return Grocery;
	}

	public void setGrocery(String grocery) {
		Grocery = grocery;
	}

	public String getToys() {
		return Toys;
	}

	public void setToys(String toys) {
		Toys = toys;
	}

	public String getTwoWheels() {
		return twoWheels;
	}

	public void setTwoWheels(String twoWheels) {
		this.twoWheels = twoWheels;
	}

	public String getAutomobiles() {
		return Automobiles;
	}

	public void setAutomobiles(String automobiles) {
		Automobiles = automobiles;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}
	
	
	
}
