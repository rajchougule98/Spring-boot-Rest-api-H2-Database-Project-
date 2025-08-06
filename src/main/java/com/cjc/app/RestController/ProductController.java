package com.cjc.app.RestController;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.Service.ProductService;
import com.cjc.app.model.Product;

@RestController
public class ProductController {

	@Autowired
	ProductService productservice;
	
	
	
	
	@PostMapping(value="/addProduct")
	public Product addProduct(@RequestBody Product product) {
		
		Product saveproduct=productservice.saveProduct(product);
		return saveproduct;
	}
	// Pagination url:-> http://localhost:9012/getProductsByPage?
	@GetMapping(value="/getProductsByPage")
public ResponseEntity<List<Product>> getProductByPage(@RequestParam int page,@RequestParam int size){
	
		
	List<Product>products	=productservice.getproductByPage(page,size);
		return new ResponseEntity<List<Product>>(products, HttpStatus.OK);
}
	
}
