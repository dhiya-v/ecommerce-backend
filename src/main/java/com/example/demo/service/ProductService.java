package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.EcommerceProduct;
import com.example.demo.repository.EcommerceProductRepository;

@Service
public class ProductService {

	@Autowired
	private EcommerceProductRepository repo;
	
	
	public EcommerceProduct createProduct(EcommerceProduct p){
		return repo.save(p); 
	}
	
	public List<EcommerceProduct> getAll(){
		return repo.findAll();	
	}
	
	public EcommerceProduct getById(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	public String deleteById(Long id) {
		repo.deleteById(id);
		return "Product Deleted";
	}
	
	
	public EcommerceProduct update(Long id,EcommerceProduct newData) {
		EcommerceProduct p = repo.findById(id).orElse(null);
		
		if(p == null) { 
			return null;
		} 
		p.setName(newData.getName());
		p.setPrice(newData.getPrice());
		
		return repo.save(p);
	}
	
	public List<EcommerceProduct> search(String name)
	{
		return repo.findByNameContaining(name);
	}
	
	
	
}
