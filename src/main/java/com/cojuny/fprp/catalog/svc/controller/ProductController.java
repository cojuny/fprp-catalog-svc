package com.cojuny.fprp.catalog.svc.controller;

import com.cojuny.fprp.catalog.svc.dto.ProductRequest;
import com.cojuny.fprp.catalog.svc.dto.ProductResponse;
import com.cojuny.fprp.catalog.svc.service.ProductService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    /**
     * GET /products
     * GET /products?category=LAPTOP
     */
    @GetMapping
    public ResponseEntity<List<ProductResponse>> list(
            @RequestParam(required = false) String category) {

        return ResponseEntity.ok(service.list(category));
    }

    /**
     * GET /products/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> get(@PathVariable String id) {

        return ResponseEntity.ok(service.get(id));
    }

    /**
     * POST /products
     */
    @PostMapping
    public ResponseEntity<ProductResponse> create(
            @RequestBody ProductRequest request) {

        ProductResponse created = service.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    /**
     * PUT /products/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable String id,
            @RequestBody ProductRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    /**
     * DELETE /products/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
