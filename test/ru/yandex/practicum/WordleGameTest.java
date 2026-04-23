package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.PrintWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WordleGameTest {

    private WordleGame game;;

    @BeforeEach
    void createWordsList() {
        WordleDictionary dictionary = new WordleDictionary(List.of("барон", "барин", "баран", "кошка", "ершик", "аборт",
                "лейка"));
        PrintWriter log = new PrintWriter(System.out, true);
        game = new WordleGame(dictionary, log, "барон");
    }

    @Test
    public void processGuessShouldReturnHint() throws WordleGameException {
        String result = game.processGuess("барин");
        assertEquals("+++-+", result);
    }

    @Test
    public void processGuessShouldFinishGameIfAnswer() throws WordleGameException {
        String result = game.processGuess("барон");
        assertEquals("Вы выиграли! Загаданное слово: барон", result);
        assertTrue(game.isFinished());
    }

    @Test
    void processGuessShouldThrowIfWordLengthInvalid() {
        assertThrows(InvalidWordLengthException.class, () -> game.processGuess("дом"));
    }

    @Test
    void processGuessShouldThrowIfCharactersInvalid() {
        assertThrows(InvalidCharactersException.class, () -> game.processGuess("hello"));
    }

    @Test
    void processGuessShouldThrowIfWordNotInDictionary() {
        assertThrows(WordNotFoundInDictionaryException.class, () -> game.processGuess("лампа"));
    }

    @Test
    void processGuessShouldReturnHintForFirstEnter() throws WordleGameException {
        String result = game.processGuess("");
        assertNotNull(result);
        assertTrue(!result.isBlank());
        assertEquals(5, result.length());
    }

    @Test
    void processGuessShouldFinishIfStepsMoreThanSix() {
        game.processGuess("барин");
        game.processGuess("баран");
        game.processGuess("лейка");
        game.processGuess("кошка");
        game.processGuess("аборт");
        assertEquals("Вы проиграли. Загаданное слово: барон", game.processGuess("лейка"));
        assertTrue(game.isFinished());
    }

    @Test
    void processGuessShouldThrowAfterGameFinished() throws WordleGameException {
        game.processGuess("барон");

        assertThrows(IllegalStateException.class,
                () -> game.processGuess("барин"));
    }
}
