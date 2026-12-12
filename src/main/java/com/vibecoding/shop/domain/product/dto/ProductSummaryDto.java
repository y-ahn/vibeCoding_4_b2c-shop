package com.vibecoding.shop.domain.product.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class ProductSummaryDto {
    private Long   id;
    private String name;
    private int    price;
    private int    stock;
    private String categoryName;

    /** QueryDSL Projections.constructor(id, name, price, stock)용 — 카테고리는 아직 조인하지 않는다 */
    public ProductSummaryDto(Long id, String name, int price, int stock) {
        this(id, name, price, stock, null);
    }
}
