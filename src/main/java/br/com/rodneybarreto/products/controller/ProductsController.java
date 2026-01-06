package br.com.rodneybarreto.products.controller;

import br.com.rodneybarreto.products.domain.dto.ProductRequest;
import br.com.rodneybarreto.products.domain.dto.ProductResponse;
import br.com.rodneybarreto.products.domain.model.Product;
import br.com.rodneybarreto.products.service.ProductsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductsController {

    private final ProductsService service;

    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> create(@Valid @RequestBody ProductRequest req, UriComponentsBuilder uriBuilder) {
        Product product = service.create(req);
        URI uri = uriBuilder.path("/{id}").buildAndExpand(product.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @GetMapping(produces = APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ProductResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductResponse> findById(@PathVariable long id) {
        return ResponseEntity.ok(service.findById(id));
    }

}
