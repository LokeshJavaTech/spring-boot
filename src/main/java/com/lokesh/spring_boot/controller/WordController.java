package com.lokesh.spring_boot.controller;

import com.lokesh.spring_boot.model.Word;
import com.lokesh.spring_boot.service.WordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
* Test Redis functionality
* */

@RestController
@RequestMapping("/api/word")
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    @PostMapping
    public ResponseEntity<Word> addWord(@RequestBody Word word) {
        System.out.println("-- Controller called to ADD word : " + word);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(wordService.addWord(word));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Word> findWord(@PathVariable Long id) {
        System.out.println("-- Controller called to FIND word by id : " + id);
        return ResponseEntity.ok(wordService.findWordById(id));
    }

    @GetMapping
    public ResponseEntity<List<Word>> findAllWords() {
        System.out.println("-- Controller called to FIND all words");
        return ResponseEntity.ok(wordService.findAllWords());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Word> updateWord(@PathVariable long id, @RequestBody Word word) {
        System.out.println("-- Controller called to UPDATE word id : " + id + ", with : " + word);
        return ResponseEntity.ok(wordService.updateWord(id, word));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteWord(@PathVariable long id){
        System.out.println("-- Controller called to DELETE word id : " + id);
        wordService.deleteWord(id);
        return ResponseEntity.ok().build();
    }
}
