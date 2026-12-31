package in.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.main.model.EmployeeModel;
import in.main.repo.EmployeeRepo;

@Controller
public class EmployeeController {
	@Autowired private EmployeeRepo repo;

	@GetMapping("/")
	public String list(Model model) {
	model.addAttribute("products", repo.findAll());
	return "list";
	}

	@GetMapping("/new")
	public String createForm(Model model) {
	model.addAttribute("product", new EmployeeModel());
	return "form";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute EmployeeModel product) {
	repo.save(product);
	return "redirect:/";
	}

	@GetMapping("/edit/{id}")
public String edit(@PathVariable Long id, Model model) {
	model.addAttribute("product", repo.findById(id).orElseThrow());
	return "form";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
	repo.deleteById(id);
	return "redirect:/";
	}
}
