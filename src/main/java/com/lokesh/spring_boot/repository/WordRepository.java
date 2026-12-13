package com.lokesh.spring_boot.repository;

import com.lokesh.spring_boot.model.Word;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Component
public class WordRepository {

    private final AtomicLong atomicLong;
    private List<Word> wordList;
    
    public WordRepository() {
        atomicLong = new AtomicLong(0);
        wordList = new ArrayList<>();
    }
    
    public Word addWord(Word word) {
        System.out.println("-- DB called to ADD word : " + word);
        word.setId(atomicLong.incrementAndGet());
        wordList.add(word);
        return word;
    }

    public List<Word> findWord(String word) {
        System.out.println("-- DB called to FIND word : " + word);
        return wordList.stream()
                .filter(w -> w.getWord().equalsIgnoreCase(word))
                .collect(Collectors.toList());
    }

    public List<Word> findAllWords() {
        System.out.println("-- DB called to FIND all words");
        return wordList;
    }

    public void updateWord(long id, Word word) {
        System.out.println("-- DB called to UPDATE word id : " + id + ", with : " + word);
        List<Word> updatedWordList = wordList.stream()
                .filter(Predicate.not(w -> w.getId().equals(id)))
                .collect(Collectors.toList());
        if (wordList.size() != updatedWordList.size()) {
            wordList = updatedWordList;
            word.setId(id);
            wordList.add(word);
        }
    }

    public void deleteWord(long id){
        System.out.println("-- DB called to DELETE id : " + id);
        wordList = wordList.stream()
                .filter(Predicate.not(w -> w.getId().equals(id)))
                .collect(Collectors.toList());
    }
}