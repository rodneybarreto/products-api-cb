package br.com.rodneybarreto.products.service;

import br.com.rodneybarreto.products.client.EvaluationClient;
import br.com.rodneybarreto.products.domain.dto.EvaluationResponse;
import br.com.rodneybarreto.products.domain.dto.ProductRequest;
import br.com.rodneybarreto.products.domain.dto.ProductResponse;
import br.com.rodneybarreto.products.domain.model.Product;
import br.com.rodneybarreto.products.repository.ProductsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductsService {

    private final ProductsRepository repository;
    private final EvaluationClient evaluationClient;

    @Transactional
    public Product create(ProductRequest request) {
        Product product = Product.builder().name(request.name()).build();
        return repository.save(product);
    }

    public List<ProductResponse> findAll() {
        return repository.findAll().stream().map(ProductResponse::new).toList();
    }

    public ProductResponse findById(Long id) {
        Product product = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        List<EvaluationResponse> evaluations = evaluationClient.retrieveAllByProductId(id);
        return ProductResponse.builder().id(product.getId()).name(product.getName()).evaluations(evaluations).build();
    }

}
