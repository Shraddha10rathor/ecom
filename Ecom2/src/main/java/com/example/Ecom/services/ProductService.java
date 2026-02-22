package com.example.Ecom.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Ecom.entity.Product;
import com.example.Ecom.repository.ProductRepository;

@Service
public class ProductService {
	
	//Dependency injection
	//1.Field injection
	@Autowired
	private ProductRepository repo;
	
	//2.Setter Injection
	//3.Constructor Injection
	//private ProductRepository repo2;
	//public ProductService( ProductRepository repo2) {
	//	this.repo2 = repo2;
	//}
	
	public List<Product> getAllProduct(){
		return repo.findAll();
	}
	
	public String createProduct(Product product) {
		repo.save(product);
		return "product created!";
	}
	
	public Product findById(Long productId) {
		return repo.findById(productId)
				.orElseThrow(() -> new RuntimeException("Product Not found in db"));
	}
	
	public String delete(Long productId) {
		repo.deleteById(productId);
		return "product deleted!";
	}

	
	public List<Product> findByName(String name){
		return repo.findByName(name);
	}
	
	public List<Product> getProductsByName(String name, float price) {
		return repo.findByNameAndPrice(name, price);
	}

	public List<Product> getProductsByNameJPQL(String name) {
		return repo.findByNameJPQL(name);
	}

	public List<Product> findByPrice(float price) {
		return  repo.findByPrice(price);
	}
	
	
}
