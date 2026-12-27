package io.github.volcano56v.retailadminpanel.dto;

public record ProductResponse(
        String id,
        String barcode,
        String name,
        String category,
        Double salePrice,
        Integer stock,
        boolean lowStock // Campo calculado en el service (stock <= minStock)
) {}
