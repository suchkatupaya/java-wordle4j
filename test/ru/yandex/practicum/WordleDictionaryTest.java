package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WordleDictionaryTest {

    private WordleDictionary dictionary;

    @BeforeEach
    void createWordsList() {
        dictionary = new WordleDictionary(List.of("барон", "барин", "баран", "кошка"));
    }

    @Test
    void containsShouldReturnTrueForWord() {
        assertTrue(dictionary.contains("барон"));
    }

    @Test
    void containsShouldNormalizeWord() {
        WordleDictionary dictionaryTest = new WordleDictionary(List.of("ершик"));
        assertTrue(dictionaryTest.contains("Ёршик"));
    }

    @Test
    void containsShouldReturnFalseWord() {
        assertFalse(dictionary.contains("лампа"));
    }

    @Test
    void shouldNotEmptyDictionaryCheck() {
        assertThrows(IllegalArgumentException.class, () -> new WordleDictionary(new ArrayList<>()));
    }

}
