package com.cdac.product;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {
	List<Product> list = new ArrayList<>();

	@GetMapping("/index")
	public String getIndex() {
		return "index";
	}
	
	@PostMapping("/save")
	public String saveData(
			@RequestParam ("pid") int id,
			@RequestParam ("pname") String name,
			@RequestParam ("price") double price,
			@RequestParam ("quantity") int quantity,
			Model model
			) {
		Product product = new Product(id, name, price, quantity);
		list.add(product);
		if(list != null) {
			model.addAttribute("msg","Product Registered Successfully ");
		}else {
			model.addAttribute("msg","Registration Failed ! ");
		}
		return "success";
	}
	
	@GetMapping("/success")
	public String success(
			Model model
			) {
		model.addAttribute("product",list);
		return "success";
	}
	
	@GetMapping("/view")
	public String view(Model model) {
		model.addAttribute("product",list);
		return "view";
	}
}
