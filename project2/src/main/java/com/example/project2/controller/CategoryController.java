package com.example.project2.controller;

import com.example.project2.model.Category;
import com.example.project2.service.CategoryService;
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
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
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
        Page<Category> categories = categoryService.search(q, pageable);
        model.addAttribute("categories", categories);
        model.addAttribute("q", q);
        return "categories";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("category", new Category());
        return "category-form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("category") Category category,
                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "category-form";
        }
        categoryService.create(category);
        return "redirect:/categories";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Category category = categoryService.get(id).orElseThrow();
        model.addAttribute("category", category);
        return "category-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                        @Valid @ModelAttribute("category") Category category,
                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "category-form";
        }
        categoryService.update(id, category);
        return "redirect:/categories";
    }

    @PostMapping("/{id}/soft-delete")
    public String softDelete(@PathVariable Long id) {
        categoryService.softDelete(id);
        return "redirect:/categories";
    }

    @PostMapping("/{id}/hard-delete")
    public String hardDelete(@PathVariable Long id) {
        categoryService.hardDelete(id);
        return "redirect:/categories";
    }
}
