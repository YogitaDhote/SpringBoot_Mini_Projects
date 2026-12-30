package com.cdac.product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class ProductDao {

	@Autowired
	private ProductRepository repository;
	
	//insert Product
	
	public int insertProduct(Product p) {
		Product result = repository.save(p);
		if(result != null) {
			return 1;
		}
		return 0;
	}
	
	//View All Products
	
	public List<Product> getAllProduct(){
		List<Product> products = repository.findAll();
		return products;
	}
	
	// get Product By Id
	public Product getProductById(int id) {
		Product product = repository.findById(id).orElse(null);
		return product;
	}
	
	// Update Product 
	public int updateProduct(Product p) {
		if(repository.existsById(p.getPid())) {
			repository.save(p);
			return 1;
		}
		return 0;
	}
	
	//Delete Product
	public int deleteProduct(int id) {
		if(repository.existsById(id)) {
			repository.deleteById(id);
			return 1;
		}
		return 0;
	}
}






