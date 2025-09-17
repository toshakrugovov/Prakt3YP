package com.example.project2.controller;

import com.example.project2.model.Product;
import com.example.project2.service.CategoryService;
import com.example.project2.service.ProductService;
import com.example.project2.service.SupplierService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;
	private final CategoryService categoryService;
	private final SupplierService supplierService;

	public ProductController(ProductService productService,
	                        CategoryService categoryService,
	                        SupplierService supplierService) {
		this.productService = productService;
		this.categoryService = categoryService;
		this.supplierService = supplierService;
	}

	@GetMapping
	public String list(@RequestParam(required = false) String q,
	                  @RequestParam(required = false) Long categoryId,
	                  @RequestParam(required = false) Long supplierId,
	                  @RequestParam(defaultValue = "0") int page,
	                  @RequestParam(defaultValue = "10") int size,
	                  @RequestParam(defaultValue = "id") String sort,
	                  @RequestParam(defaultValue = "asc") String dir,
	                  Model model) {
		Sort.Direction direction = "desc".equalsIgnoreCase(dir) ? Sort.Direction.DESC : Sort.Direction.ASC;
		Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
		Page<Product> products = productService.search(q, categoryId, supplierId, pageable);
		model.addAttribute("products", products);
		model.addAttribute("q", q);
		model.addAttribute("categoryId", categoryId);
		model.addAttribute("supplierId", supplierId);
		model.addAttribute("categories", categoryService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
		model.addAttribute("suppliers", supplierService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
		return "products";
	}

	@GetMapping("/create")
	public String createForm(Model model) {
		model.addAttribute("product", new Product());
		model.addAttribute("categories", categoryService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
		model.addAttribute("suppliers", supplierService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
		return "product-form";
	}

	@PostMapping
	public String create(@Valid @ModelAttribute("product") Product product,
	                    BindingResult bindingResult,
	                    Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("categories", categoryService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
			model.addAttribute("suppliers", supplierService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
			return "product-form";
		}
		productService.create(product);
		return "redirect:/products";
	}

	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Long id, Model model) {
		Product product = productService.get(id).orElseThrow();
		model.addAttribute("product", product);
		model.addAttribute("categories", categoryService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
		model.addAttribute("suppliers", supplierService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
		return "product-form";
	}

	@PostMapping("/{id}")
	public String update(@PathVariable Long id,
	                    @Valid @ModelAttribute("product") Product product,
	                    BindingResult bindingResult,
	                    Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("categories", categoryService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
			model.addAttribute("suppliers", supplierService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
			return "product-form";
		}
		productService.update(id, product);
		return "redirect:/products";
	}

	@PostMapping("/{id}/soft-delete")
	public String softDelete(@PathVariable Long id) {
		productService.softDelete(id);
		return "redirect:/products";
	}

	@PostMapping("/{id}/hard-delete")
	public String hardDelete(@PathVariable Long id) {
		productService.hardDelete(id);
		return "redirect:/products";
	}
}


