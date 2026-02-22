package com.cojuny.fprp.catalog.svc.service;

import com.cojuny.fprp.catalog.svc.dto.ProductRequest;
import com.cojuny.fprp.catalog.svc.dto.ProductResponse;
import com.cojuny.fprp.catalog.svc.entity.Product;
import com.cojuny.fprp.catalog.svc.exception.ProductNotFoundException;
import com.cojuny.fprp.catalog.svc.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public List<ProductResponse> list(String category) {

        List<Product> products = (category != null)
                ? repository.findByCategoryAndActiveTrue(category)
                : repository.findByActiveTrue();

        return products.stream().map(this::toResponse).toList();
    }

    public ProductResponse get(String id) {
        Product product = repository.findById(id)
                .filter(Product::getActive)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return toResponse(product);
    }

    public ProductResponse create(ProductRequest request) {

        Product product = Product.builder()
                .id(request.id())
                .name(request.name())
                .description(request.description())
                .category(request.category())
                .price(request.price())
                .currency(request.currency())
                .active(true)
                .build();

        return toResponse(repository.save(product));
    }

    public ProductResponse update(String id, ProductRequest request) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setName(request.name());
        product.setDescription(request.description());
        product.setCategory(request.category());
        product.setPrice(request.price());
        product.setCurrency(request.currency());

        return toResponse(repository.save(product));
    }

    public void delete(String id) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setActive(false);
        repository.save(product);
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getCategory(),
                product.getPrice(),
                product.getCurrency()
        );
    }
}