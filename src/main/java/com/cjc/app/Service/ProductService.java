package com.cjc.app.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cjc.app.model.Product;

@Service
public interface ProductService {

	Product saveProduct(Product product);

	

	List<Product> getproductByPage(int page, int size);

	

	

	

	

	

}
