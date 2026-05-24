package com.company.inventory.product;

import com.company.inventory.product.model.Product;
import com.company.inventory.product.model.ProductDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDTO toDTO(Product entity) {
        if (entity == null) return null;
        return new ProductDTO(
                entity.getId(),
                entity.getName(),
                entity.getQuantity(),
                entity.getPrice(),
                entity.getCategory()
        );
    }

    public Product toEntity(ProductDTO dto) {
        if (dto == null) return null;
        return new Product(
                dto.getId(),
                dto.getName(),
                dto.getQuantity(),
                dto.getPrice(),
                dto.getCategory()
        );
    }
}