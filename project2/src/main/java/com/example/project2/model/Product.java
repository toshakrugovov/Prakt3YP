package com.example.project2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "products")
public class Product extends BaseEntity {

	@NotBlank
	@Size(max = 150)
	@Column(nullable = false, length = 150)
	private String name;

	@NotBlank
	@Size(max = 50)
	@Column(nullable = false, unique = true, length = 50)
	private String sku;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = true)
	@Column(nullable = false, precision = 18, scale = 2)
	private java.math.BigDecimal price;

	@NotNull
	@Min(0)
	@Column(nullable = false)
	private Integer stock;

	@NotNull
	@ManyToOne(optional = false)
	@JoinColumn(name = "category_id", nullable = false)
	private Category category;

	@ManyToOne
	@JoinColumn(name = "supplier_id")
	private Supplier supplier;

	@OneToOne(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private ProductDetail detail;

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }

	public java.math.BigDecimal getPrice() { return price; }
	public void setPrice(java.math.BigDecimal price) { this.price = price; }

	public Integer getStock() { return stock; }
	public void setStock(Integer stock) { this.stock = stock; }

	public Category getCategory() { return category; }
	public void setCategory(Category category) { this.category = category; }

	public Supplier getSupplier() { return supplier; }
	public void setSupplier(Supplier supplier) { this.supplier = supplier; }

	public ProductDetail getDetail() { return detail; }
	public void setDetail(ProductDetail detail) {
		this.detail = detail;
		if (detail != null) {
			detail.setProduct(this);
		}
	}
}


