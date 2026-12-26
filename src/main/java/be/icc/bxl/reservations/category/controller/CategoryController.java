package be.icc.bxl.reservations.category.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.access.prepost.PreAuthorize;

import be.icc.bxl.reservations.category.entity.Category;
import be.icc.bxl.reservations.category.service.CategoryService;

import jakarta.validation.Valid;

@Controller
public class CategoryController {

    @Autowired
    CategoryService service;

    // Afficher toutes les catégories
    @GetMapping("/categories")
    public String index(Model model) {

        List<Category> categories = service.getAllCategories();

        model.addAttribute("categories", categories);
        model.addAttribute("title", "Liste des catégories");

        return "category/index";
    }

    // Afficher une catégorie
    @GetMapping("/categories/{id}")
    public String show(Model model, @PathVariable long id) {

        Category category = service.getCategory(id);

        if (category == null) {
            return "redirect:/categories";
        }

        model.addAttribute("category", category);
        model.addAttribute("title", "Fiche d'une catégorie");

        return "category/show";
    }

    // Formulaire de création
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/categories/create")
    public String create(Model model) {

        if (!model.containsAttribute("category")) {
            model.addAttribute("category", new Category());
        }

        return "category/create";
    }

    // Enregistrer une catégorie
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/categories/create")
    public String store(
            @Valid @ModelAttribute Category category,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirAttrs) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("errorMessage",
                    "Échec de la création de la catégorie !");

            return "category/create";
        }

        service.addCategory(category);

        redirAttrs.addFlashAttribute(
                "successMessage",
                "Catégorie créée avec succès.");

        return "redirect:/categories/" + category.getId();
    }

    // Formulaire de modification
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/categories/{id}/edit")
    public String edit(Model model, @PathVariable long id) {

        Category category = service.getCategory(id);

        if (category == null) {
            return "redirect:/categories";
        }

        model.addAttribute("category", category);
        model.addAttribute("back", "/categories/" + id);

        return "category/edit";
    }

    // Modifier une catégorie
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/categories/{id}/edit")
    public String update(
            @Valid @ModelAttribute Category category,
            BindingResult bindingResult,
            @PathVariable long id,
            Model model,
            RedirectAttributes redirAttrs) {

        if (bindingResult.hasErrors()) {

            model.addAttribute("errorMessage",
                    "Échec de la modification de la catégorie !");

            model.addAttribute("back", "/categories/" + id);

            return "category/edit";
        }

        if (service.getCategory(id) == null) {
            return "redirect:/categories";
        }

        service.updateCategory(id, category);

        redirAttrs.addFlashAttribute(
                "successMessage",
                "Catégorie modifiée avec succès.");

        return "redirect:/categories/" + id;
    }

    // Supprimer une catégorie
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/categories/{id}")
    public String delete(
            @PathVariable long id,
            RedirectAttributes redirAttrs) {

        Category existing = service.getCategory(id);

        if (existing != null) {

            service.deleteCategory(id);

            redirAttrs.addFlashAttribute(
                    "successMessage",
                    "Catégorie supprimée avec succès.");

        } else {

            redirAttrs.addFlashAttribute(
                    "errorMessage",
                    "Échec de la suppression de la catégorie !");
        }

        return "redirect:/categories";
    }
}