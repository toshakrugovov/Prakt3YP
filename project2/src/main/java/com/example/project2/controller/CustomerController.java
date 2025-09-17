package com.example.project2.controller;

import com.example.project2.model.Customer;
import com.example.project2.service.CustomerService;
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
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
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
        Page<Customer> customers = customerService.search(q, pageable);
        model.addAttribute("customers", customers);
        model.addAttribute("q", q);
        return "customers";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer-form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("customer") Customer customer,
                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "customer-form";
        }
        customerService.create(customer);
        return "redirect:/customers";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Customer customer = customerService.get(id).orElseThrow();
        model.addAttribute("customer", customer);
        return "customer-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("customer") Customer customer,
                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "customer-form";
        }
        customerService.update(id, customer);
        return "redirect:/customers";
    }

    @PostMapping("/{id}/soft-delete")
    public String softDelete(@PathVariable Long id) {
        customerService.softDelete(id);
        return "redirect:/customers";
    }

    @PostMapping("/{id}/hard-delete")
    public String hardDelete(@PathVariable Long id) {
        customerService.hardDelete(id);
        return "redirect:/customers";
    }
}
