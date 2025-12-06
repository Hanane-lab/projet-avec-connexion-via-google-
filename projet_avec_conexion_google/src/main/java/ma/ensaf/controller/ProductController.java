package ma.ensaf.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ma.ensaf.entity.Product;
import ma.ensaf.repository.ProductRepository;

@RestController
@CrossOrigin("*")
@RequestMapping("/products")
public class ProductController {

    private ProductRepository repo;

    @GetMapping
    public List<Product> getProducts(){
        return repo.findAll();
    }
}

