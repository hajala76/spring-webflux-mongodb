package com.ah.mongo.utils;

import org.springframework.beans.BeanUtils;

import com.ah.mongo.dto.ProductDto;
import com.ah.mongo.entity.Product;

public class AppUtils {


    public static ProductDto entityToDto(Product product) {
        ProductDto productDto = new ProductDto();
        BeanUtils.copyProperties(product, productDto);
        return productDto;
    }

    public static Product dtoToEntity(ProductDto productDto) {
        Product product = new Product();
        BeanUtils.copyProperties(productDto, product);
        return product;
    }
}
