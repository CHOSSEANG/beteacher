package icd3.commerce.beteacher.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import icd3.commerce.beteacher.entity.Note;
import icd3.commerce.beteacher.service.NoteService;
import lombok.RequiredArgsConstructor;

@RestController("/note")
@RequiredArgsConstructor
public class NoteController {
	private final NoteService noteService;

	@PostMapping("/save")
	public Note save(@RequestBody Note note){
		return noteService.save(note);
	}

	@PostMapping("/update")
	public Note update(@RequestBody Note note){
		return noteService.save(note);
	}

	@GetMapping("/find")
	public Note retrieve(@RequestParam Long id){
		return noteService.findById(id);
	}

	@GetMapping("/findAll")
	public List<Note> retrieveAll(){
		return noteService.findAll();
	}
}
