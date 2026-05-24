package com.company.inventory.product.validator;

import com.company.inventory.product.model.ProductDTO;

class ProductValidator {

    String validateBusinessRules(ProductDTO dto) {
        if (dto.getName() != null && dto.getName().length() > 100) {
            return "Product name too long (max 100 chars)";
        }
        return null;
    }
}
