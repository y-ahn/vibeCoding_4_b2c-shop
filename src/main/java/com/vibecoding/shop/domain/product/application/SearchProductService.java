package com.vibecoding.shop.domain.product.application;

import com.vibecoding.shop.domain.product.adapter.out.persistence.ProductJpaRepository;
import com.vibecoding.shop.domain.product.dto.ProductSearchCondition;
import com.vibecoding.shop.domain.product.dto.ProductSummaryDto;
import com.vibecoding.shop.domain.product.port.in.SearchProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** PART 3.6 — CQRS: 읽기 전용 Use Case 구현 (QueryDSL DTO 조회) */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class SearchProductService implements SearchProductUseCase {

    private final ProductJpaRepository productRepository;

    @Override
    public Page<ProductSummaryDto> searchProducts(ProductSearchCondition condition, Pageable pageable) {
        return productRepository.search(condition, pageable);
    }
}
