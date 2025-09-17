package com.example.project2.controller;

import com.example.project2.model.Supplier;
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
@RequestMapping("/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String q,
                      @RequestParam(defaultValue = "0") int page,
                      @RequestParam(defaultValue = "10") int size,
                      @RequestParam(defaultValue = "id") String sort,
                      @RequestParam(defaultValue = "asc") String dir,
                      Model model) {
        Sort.Direction direction = "desc".equalsIgnoreCase(dir) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));
        Page<Supplier> suppliers = supplierService.search(q, pageable);
        model.addAttribute("suppliers", suppliers);
        model.addAttribute("q", q);
        return "suppliers";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "supplier-form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("supplier") Supplier supplier,
                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "supplier-form";
        }
        supplierService.create(supplier);
        return "redirect:/suppliers";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Supplier supplier = supplierService.get(id).orElseThrow();
        model.addAttribute("supplier", supplier);
        return "supplier-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("supplier") Supplier supplier,
                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "supplier-form";
        }
        supplierService.update(id, supplier);
        return "redirect:/suppliers";
    }

    @PostMapping("/{id}/soft-delete")
    public String softDelete(@PathVariable Long id) {
        supplierService.softDelete(id);
        return "redirect:/suppliers";
    }

    @PostMapping("/{id}/hard-delete")
    public String hardDelete(@PathVariable Long id) {
        supplierService.hardDelete(id);
        return "redirect:/suppliers";
    }
}
