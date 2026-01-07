package br.com.rodneybarreto.products.client;

import br.com.rodneybarreto.products.domain.dto.EvaluationResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class EvaluationClient {

    private final RestClient restClient;
    private final Map<Long, List<EvaluationResponse>> cache = new HashMap<>();

    @CircuitBreaker(name = "evaluations-api-cb", fallbackMethod = "getEvaluationsFromCache")
    public List<EvaluationResponse> retrieveAllByProductId(Long productId) {
        return this.getEvaluationsFromService(productId);
    }

    private List<EvaluationResponse> getEvaluationsFromService(Long productId) {
        log.info("Retrieving evaluations for product with id {}", productId);
        var evaluations = restClient.get()
                .uri("/products/{id}", productId)
                .retrieve()
                .body(new ParameterizedTypeReference<List<EvaluationResponse>>() { });

        log.info("Store evaluations in cache for product");
        cache.put(productId, evaluations);

        return evaluations;
    }

    private List<EvaluationResponse> getEvaluationsFromCache(Long productId, Throwable e) {
        log.error("Error message {}", e.getMessage());
        log.info("Retrieving evaluations from cache for product with id {}", productId);
        return cache.getOrDefault(productId, Collections.emptyList());
    }

}
