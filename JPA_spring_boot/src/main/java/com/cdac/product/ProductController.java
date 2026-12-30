package com.cdac.product;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {
	
	@Autowired
	private ProductDao dao;
	
	// Display Login
	@GetMapping("/")
	public String getLogin() {
		return "login";
	}
	
	@PostMapping("/login")
	public String postLogin(
			@RequestParam ("username") String name,
			@RequestParam ("password") String password,
			Model model
			) {
		if("TopG".equals(name) && "topg@123".equals(password)) {
			model.addAttribute("name",name);
			return "index";
		}
		return "login";
	}
	
	// Display Form
	@GetMapping("/index")
	public String getIndex() {
		return "index";
	}
	
	@PostMapping("/save")
	public String postIndex(
			@ModelAttribute Product p, Model model
			) {
		int result = dao.insertProduct(p);
		if(result>0) {
			model.addAttribute("msg","Product Registered Successfully ");
		}else {
			model.addAttribute("msg","Registration Failed ! ");
		}
		return "success";
	}
	
	//View All Product
	@GetMapping("/view")
	public String view(Model model) {
		List<Product> products = dao.getAllProduct();
		model.addAttribute("products",products);
		return "view";
	}
	
	
	// Display Edit Form
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable int id, Model model) {

        Product p = dao.getProductById(id);

        if (p == null) {
            return "redirect:/view";
        }

        model.addAttribute("product", p);

        return "edit";
    }

    // Delete Product
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {

        dao.deleteProduct(id);

        return "redirect:/view";
    }
    
 // Update Product
    @PostMapping("/update")
    public String updateProduct(@ModelAttribute Product p) {

        dao.updateProduct(p);

        return "redirect:/view";
    }

}










