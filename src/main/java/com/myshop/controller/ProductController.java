package com.myshop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.myshop.model.Product;
import com.myshop.request.ProductRequest;
import com.myshop.response.ProductResponse;
import com.myshop.service.ProductService;
import com.myshop.service.StatusService;

@RestController
public class ProductController {
	
    @Autowired
    private ProductService productService;
    
    @Autowired
    private StatusService statusService;
   
    
    
	@GetMapping("/product/ping")
	public String ping()  {
		return "Yes, I am working";
	}
    
    @PostMapping(path= "/product/add", consumes = "application/json", produces= "application/json")
    public ProductResponse addProduct(@RequestBody ProductRequest productRequest){
    	ProductController productController = new ProductController();
    	Product p= new Product();
    	p.setName(productRequest.getName());
    	p.setDescription(productRequest.getDescription());
    	p.setPrice(productRequest.getPrice());
    	p.setProductCode(productRequest.getProductCode());
    	p.setStatus(statusService.get(productRequest.getStatus())); 
     return productController.setProductValues(productService.save(p));
    }
    
    @PutMapping(path= "/product/update", consumes = "application/json", produces= "application/json")
    public ProductResponse updateProduct(@RequestBody ProductRequest productRequest) {
    	ProductController productController = new ProductController();
    	ProductResponse productResponse = new ProductResponse();
    	Product existingProduct = productService.get(productRequest.getId());
    	if(existingProduct != null) {
    		existingProduct.setName(productRequest.getName());
    		existingProduct.setDescription(productRequest.getDescription());
    		existingProduct.setPrice(productRequest.getPrice());
    		existingProduct.setProductCode(productRequest.getProductCode());
    		existingProduct.setStatus(statusService.get(productRequest.getStatus()));
    		productResponse = productController.setProductValues(productService.save(existingProduct));
    	}
    	return productResponse;
    }
    
    @GetMapping("/product/get/{id}")
    public Product getProduct(@PathVariable("id") Integer id) {
    	return productService.get(id);
    }
    
    private ProductResponse setProductValues(Product p) {
    	ProductResponse productResponse = new ProductResponse();
    	productResponse.setName(p.getName());
		productResponse.setDescription(p.getDescription());
		productResponse.setPrice(p.getPrice());
		productResponse.setProductCode(p.getProductCode());
		productResponse.setId(p.getId());
		productResponse.setStatus(p.getStatus());
		return productResponse;
    }
 
}
