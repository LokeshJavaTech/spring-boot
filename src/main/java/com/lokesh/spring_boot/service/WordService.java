package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.model.Word;
import com.lokesh.spring_boot.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.lokesh.spring_boot.utils.Constants.WORD_CACHE_NAME;

@Service
@RequiredArgsConstructor
public class WordService {

    private final WordRepository wordRepository;

    public Word addWord(Word word) {
        System.out.println("-- Service called to ADD word : " + word);
        return wordRepository.addWord(word);
    }

    @Cacheable(cacheNames = WORD_CACHE_NAME, key = "'ID_' + #id", unless = "#result == null")
    public Word findWordById(Long id) {
        System.out.println("-- Service called to FIND word by id : " + id);
        return wordRepository.findWordById(id);
    }

    @Cacheable(cacheNames = WORD_CACHE_NAME, key = "'all_dictionary_words'")
    public List<Word> findAllWords() {
        System.out.println("-- Service called to FIND all words");
        return new ArrayList<>(wordRepository.findAllWords());
    }

    @CachePut(cacheNames = WORD_CACHE_NAME, key = "'ID_' + #id")
    public Word updateWord(long id, Word word) {
        System.out.println("-- Service called to UPDATE word id : " + id + ", with : " + word);
        return wordRepository.updateWord(id, word);
    }

    @CacheEvict(cacheNames = WORD_CACHE_NAME, key = "'ID_' + #id")
    public void deleteWord(long id) {
        System.out.println("-- Service called to DELETE word id : " + id);
        wordRepository.deleteWord(id);
    }
}
