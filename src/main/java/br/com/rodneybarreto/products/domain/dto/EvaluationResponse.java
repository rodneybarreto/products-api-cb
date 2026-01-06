package br.com.rodneybarreto.products.domain.dto;

import lombok.Builder;

@Builder
public record EvaluationResponse(Integer rate, String comment, Long productId) {
}
