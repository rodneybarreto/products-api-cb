package br.com.rodneybarreto.products.domain.dto;

import br.com.rodneybarreto.products.domain.model.Product;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;

import java.util.List;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;

@Builder
@JsonInclude(NON_NULL)
public record ProductResponse(Long id, String name, List<EvaluationResponse> evaluations) {

    public ProductResponse(Product product) {
        this(product.getId(), product.getName(), null);
    }

    public ProductResponse(Product product, List<EvaluationResponse> evaluations) {
        this(product.getId(), product.getName(), evaluations);
    }

}
