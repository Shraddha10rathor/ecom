package com.example.Ecom.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.Ecom.entity.Product;
import com.example.Ecom.services.ProductService;

@RestController
@RequestMapping("/api/v1")
@RestControllerAdvice
public class ProductController {

	List<String> productList = new ArrayList<>();
	
	@Autowired
	private ProductService ser;
	
	@PostMapping("/products")
	public String productCreate(@RequestBody Product product) {
		return ser.createProduct(product);
	}
	
	@GetMapping("/products")
	public List<Product> getProducts() {
		return ser.getAllProduct();
	}
	
	@GetMapping("/{productId}")
	public Product findById(@PathVariable Long productId) {
		return ser.findById(productId);
	}

	@DeleteMapping("/{productId}")
	public String delete(@PathVariable Long productId) {
		return ser.delete(productId);
	}
	
	@GetMapping("/products/serach")
	public List<Product> searchProduct(@RequestParam String name,@RequestParam float price) {
		return ser.getProductsByName(name,price);
	}
	
	@GetMapping("/products/ser")
	public List<Product> searchProductjpql(@RequestParam String name) {
		return ser.getProductsByNameJPQL(name);
	}
	
	@GetMapping("/products/byprice")
	public List<Product> findByGreaterThanPrice(@RequestParam float price){
		return ser.findByPrice(price);
	}
	@ExceptionHandler(Exception.class)
	public String handlerException(Exception e) {
		return "An error occurred" +e.getMessage();
	}
	
}
