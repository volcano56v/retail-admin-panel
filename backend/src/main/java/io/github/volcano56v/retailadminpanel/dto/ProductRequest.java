package io.github.volcano56v.retailadminpanel.dto;

public record ProductRequest(
        String barcode,
        String name,
        String category,
        Double costPrice,
        Double salePrice,
        Integer stock,
        Integer minStock
) {}
