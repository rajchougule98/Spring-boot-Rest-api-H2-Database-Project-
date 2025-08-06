package com.cjc.app.Service;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Product;
import com.cjc.app.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	ProductRepository productrepository;

	@Override
	public Product saveProduct(Product product) {
		Product save = productrepository.save(product);
		return save;
	}

	

	@Override
	public List<Product> getproductByPage(int page, int size) {
		PageRequest pageRequest = PageRequest.of(page, size);
		Page<Product> pages = productrepository.findAll(pageRequest);
		List<Product> list = pages.getContent();
		
		return list;
	}

	

	
	
	
}
