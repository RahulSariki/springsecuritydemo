package com.learn.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
	
	@GetMapping("/products")
	public String getProducts() {
		return "Product retrieved successfully";
	}
	
	@GetMapping("/admin/products")
	public String getAdminProduct() {
		return "Product Details - ADMIN";
	}
}
