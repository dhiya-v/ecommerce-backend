package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.EcommerceProduct;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/products") //All URLs starting with /products will come here.

public class EcommerceProductController {

	@Autowired
	private ProductService service;
	
	@PostMapping
	public EcommerceProduct create(@RequestBody EcommerceProduct p) {
		return service.createProduct(p);
	}
	 
	@GetMapping 
	public List<EcommerceProduct> getAll(){ 
		return service.getAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id) {
		EcommerceProduct p= service.getById(id);
		if(p==null) {
			return ResponseEntity.status(404).body("product not found");
		}
		return ResponseEntity.ok(p);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id){
		return service.deleteById(id);	
	}
	
	@PutMapping("/{id}")
	public EcommerceProduct update(@PathVariable Long id,@RequestBody EcommerceProduct newData) {
		return service.update(id,newData);
	} 
	
	@GetMapping("/search/{name}")
	public ResponseEntity<?>  search(@PathVariable String name){
		 List<EcommerceProduct> list=service.search(name);
		
		return ResponseEntity.ok(list);
	}
}
