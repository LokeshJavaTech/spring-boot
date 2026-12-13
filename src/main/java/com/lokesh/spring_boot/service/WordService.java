package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.model.Word;
import com.lokesh.spring_boot.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WordService {

    private final WordRepository wordRepository;

    public Word addWord(Word word) {
        System.out.println("-- Service called to ADD word : " + word);
        return wordRepository.addWord(word);
    }

    public List<Word> findAllWords(String word) {
        System.out.println("-- Service called to FIND All words with word : " + word);
        if (word == null || word.isEmpty())
            return wordRepository.findAllWords();
        else
            return wordRepository.findWord(word);
    }

    public void updateWord(long id, Word word) {
        System.out.println("-- Service called to UPDATE word id : " + id + ", with : " + word);
        wordRepository.updateWord(id, word);
    }

    public void deleteWord(long id){
        System.out.println("-- Service called to DELETE word id : " + id);
        wordRepository.deleteWord(id);
    }
}
