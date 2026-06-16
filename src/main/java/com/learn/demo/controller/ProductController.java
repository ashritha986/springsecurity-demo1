package com.learn.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class ProductController {
	
	@GetMapping("/products")
	public String getProduct() {
		return "Product Retrieved Successfully";
	}
	

}
