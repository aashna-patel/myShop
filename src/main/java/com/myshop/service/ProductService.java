package com.myshop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myshop.model.Product;
import com.myshop.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
    private ProductRepository productRepository;
	
    public Product save(Product product){
        return productRepository.save(product);
    }
    
    public void delete(Product product) {
    }
    
    public Product get(Integer id) {
    	return productRepository.findById(id).orElse(null);
    }
}
