package com.lokesh.spring_boot.controller;

import com.lokesh.spring_boot.model.Word;
import com.lokesh.spring_boot.service.WordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/word")
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    @PostMapping
    public ResponseEntity<Word> addWord(@RequestBody Word word) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(wordService.addWord(word));
    }

    @GetMapping
    public ResponseEntity<List<Word>> findAllWords(@RequestParam(required = false) String word) {
        return ResponseEntity.ok(wordService.findAllWords(word));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateWord(@PathVariable long id, @RequestBody Word word) {
        wordService.updateWord(id, word);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteWord(@PathVariable long id){
        wordService.deleteWord(id);
        return ResponseEntity.ok().build();
    }
}
