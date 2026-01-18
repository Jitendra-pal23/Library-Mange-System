package com.example.exam_folder_by_jitendra_kumar_pal.controller;

import com.example.exam_folder_by_jitendra_kumar_pal.model.Product;
import com.example.exam_folder_by_jitendra_kumar_pal.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("products", service.getAll());
        return "dashboard";
    }

    @GetMapping("/add")
    public String addForm() {
        return "add-product";
    }

    @PostMapping("/save")
    public String saveProduct(
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam String description,
            @RequestParam("image") MultipartFile image
    ) throws Exception {

        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        p.setDescription(description);

        if (!image.isEmpty()) {
            String uploadDir = "src/main/resources/static/images/";
            Path path = Paths.get(uploadDir + image.getOriginalFilename());
            Files.createDirectories(path.getParent());
            Files.write(path, image.getBytes());
            p.setImageName(image.getOriginalFilename());
        }

        service.save(p);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "redirect:/";
    }
}
