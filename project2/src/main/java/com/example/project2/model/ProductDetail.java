package com.example.project2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "product_details")
public class ProductDetail extends BaseEntity {

	@OneToOne
	@JoinColumn(name = "product_id", nullable = false, unique = true)
	private Product product;

	@Size(max = 1000)
	@Column(length = 1000)
	private String description;

	@Min(0)
	@Column(name = "weight_grams")
	private Integer weightGrams;

	@Min(0)
	private Integer calories;

	@Size(max = 100)
	@Column(name = "origin_country", length = 100)
	private String originCountry;

	private Integer expirationDays;

	public Product getProduct() { return product; }
	public void setProduct(Product product) { this.product = product; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public Integer getWeightGrams() { return weightGrams; }
	public void setWeightGrams(Integer weightGrams) { this.weightGrams = weightGrams; }

	public Integer getCalories() { return calories; }
	public void setCalories(Integer calories) { this.calories = calories; }

	public String getOriginCountry() { return originCountry; }
	public void setOriginCountry(String originCountry) { this.originCountry = originCountry; }

	public Integer getExpirationDays() { return expirationDays; }
	public void setExpirationDays(Integer expirationDays) { this.expirationDays = expirationDays; }
}


