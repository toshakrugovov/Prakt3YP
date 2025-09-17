package com.example.project2.controller;

import com.example.project2.model.Order;
import com.example.project2.service.CustomerService;
import com.example.project2.service.OrderService;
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
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final CustomerService customerService;

    public OrderController(OrderService orderService, CustomerService customerService) {
        this.orderService = orderService;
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
        Page<Order> orders = orderService.search(q, pageable);
        model.addAttribute("orders", orders);
        model.addAttribute("q", q);
        return "orders";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("customers", customerService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
        return "order-form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("order") Order order,
                        BindingResult bindingResult,
                        Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customers", customerService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
            return "order-form";
        }
        orderService.create(order);
        return "redirect:/orders";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Order order = orderService.get(id).orElseThrow();
        model.addAttribute("order", order);
        model.addAttribute("customers", customerService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
        return "order-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("order") Order order,
                        BindingResult bindingResult,
                        Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customers", customerService.search(null, PageRequest.of(0, Integer.MAX_VALUE)).getContent());
            return "order-form";
        }
        orderService.update(id, order);
        return "redirect:/orders";
    }

    @PostMapping("/{id}/soft-delete")
    public String softDelete(@PathVariable Long id) {
        orderService.softDelete(id);
        return "redirect:/orders";
    }

    @PostMapping("/{id}/hard-delete")
    public String hardDelete(@PathVariable Long id) {
        orderService.hardDelete(id);
        return "redirect:/orders";
    }
}
