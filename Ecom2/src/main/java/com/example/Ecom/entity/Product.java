package com.example.Ecom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;

@Entity
@Table(name ="e_product")
public class Product {
	//ORM - object relational mapping
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY )
	Long id;
	
	@Column(name = "Product_name", nullable = false)
	String name;
	
	String description;
	
	@Min(1)
	@Column(name = "Product_price", nullable = false)
	float price;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

}
