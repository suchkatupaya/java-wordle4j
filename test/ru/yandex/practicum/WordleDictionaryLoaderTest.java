package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

public class WordleDictionaryLoaderTest {

    @Test
    void shouldContainsOnlyFiveLetterWordsAndNormalize() throws Exception {
        Path file = Files.createTempFile("words_test", ".txt");
        Files.writeString(file,
                "Барон\n" +
                        "Ёршик\n" +
                        "дом\n" +
                        "КОШКА\n",
                StandardCharsets.UTF_8);

        PrintWriter log = new PrintWriter(System.out, true);
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log, file.toString());

        WordleDictionary dictionary = loader.getWordsList();

        assertTrue(dictionary.contains("барон"));
        assertTrue(dictionary.contains("ершик"));
        assertTrue(dictionary.contains("кошка"));
        assertFalse(dictionary.contains("дом"));
    }

    @Test
    void shouldThrowWhenFileNotFound() {
        PrintWriter log = new PrintWriter(System.out, true);
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log, "no_such_file.txt");

        assertThrows(DictionaryFileNotFoundException.class, () -> loader.getWordsList());
    }

    @Test
    void shouldThrowWhenDictionaryIsEmpty() throws Exception {
        Path file = Files.createTempFile("empty_words_test", ".txt");
        Files.writeString(file,
                "дом\n" +
                        "кот\n" +
                        "мир\n",
                StandardCharsets.UTF_8);

        PrintWriter log = new PrintWriter(System.out, true);
        WordleDictionaryLoader loader = new WordleDictionaryLoader(log, file.toString());

        assertThrows(EmptyDictionaryException.class, () -> loader.getWordsList());
    }
}
