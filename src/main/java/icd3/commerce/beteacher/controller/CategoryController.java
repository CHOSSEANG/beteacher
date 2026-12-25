package icd3.commerce.beteacher.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import icd3.commerce.beteacher.entity.Category;
import icd3.commerce.beteacher.service.CategoryService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/category")
public class CategoryController {

	private final CategoryService categoryService;

	@PostMapping("/save")
	public Category save(@RequestBody Category category) {
		return categoryService.save(category);
	}

	@PostMapping("/update")
	public Category update(@RequestBody Category category) {
		return categoryService.update(category);
	}

	@GetMapping("/find")
	public Category retrieve(@RequestParam Long id){
		return categoryService.findById(id);
	}

	@GetMapping("/findAll")
	public List<Category> findAll(){
		return categoryService.findAll();
	}

	@DeleteMapping("/delete")
	public String delete(@RequestParam Long id){
		return categoryService.delete(id);
	}

}
