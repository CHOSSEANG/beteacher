package icd3.commerce.beteacher.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import icd3.commerce.beteacher.entity.Keyword;
import icd3.commerce.beteacher.service.KeywordService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/keyword")
public class KeywordController {

	private final KeywordService keywordService;

	@PostMapping("/save")
	public void save(@RequestBody Keyword keyword){
		keywordService.save(keyword);
	}

	@PostMapping("/update")
	public void update(@RequestBody Keyword keyword){
		keywordService.update(keyword);
	}

	@GetMapping("/find")
	public Keyword find(@RequestParam long keywordId){
		return keywordService.read(keywordId);
	}

	@GetMapping("/findAll")
	public List<Keyword> findAll(){
		return keywordService.findAll();
	}
}
