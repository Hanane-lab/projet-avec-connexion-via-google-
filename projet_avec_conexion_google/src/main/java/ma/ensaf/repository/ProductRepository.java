package ma.ensaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ma.ensaf.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}

