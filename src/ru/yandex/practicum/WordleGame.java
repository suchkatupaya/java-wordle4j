package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/*
в этом классе хранится словарь и состояние игры
    текущий шаг
    всё что пользователь вводил
    правильный ответ

в этом классе нужны методы, которые
    проанализируют совпадение слова с ответом
    предложат слово-подсказку с учётом всего, что вводил пользователь ранее

не забудьте про специальные типы исключений для игровых и неигровых ошибок
 */

public class WordleGame {

    private final String answer;
    private int steps;
    private final WordleDictionary dictionary;
    private final LinkedHashMap<String, String> history = new LinkedHashMap<>();
    private boolean finished;
    private final PrintWriter log;
    private final Set<String> suggestedWords = new LinkedHashSet<>();

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {
        this(dictionary, log, dictionary.getRandomWord());
    }

    public WordleGame(WordleDictionary dictionary, PrintWriter log, String answer) {
        this.dictionary = dictionary;
        this.answer = answer;
        this.log = log;
        log.println("Игра создана. Загадано слово: " + answer);
    }

    private void validateGuess(String guessWord) throws WordleGameException {
        if (guessWord.length() != 5) {
            throw new InvalidWordLengthException();
        }

        if (!guessWord.matches("[а-я]+")) {
            throw new InvalidCharactersException();
        }

        if (!dictionary.contains(guessWord)) {
            throw new WordNotFoundInDictionaryException();
        }
    }

    public String processGuess(String guessWord) {
        guessWord = guessWord.trim().toLowerCase().replace("ё", "е");

        if (finished) {
            throw new IllegalStateException("Попытка сделать ход после завершения игры.");
        }

        log.println("Ввод игрока: " +  guessWord + ", шаг: " + (steps + 1));

        if (guessWord.isBlank()) {
                String hint = findSuggestion();
                log.println("Выдана подсказка: " + hint);
                return hint;
        }

        validateGuess(guessWord);

        steps++;

        String hint = buildHint(guessWord, answer);
        history.put(guessWord, hint);
        log.println("Подсказка для слова " + guessWord + ": " + hint);

        if (guessWord.equals(answer)) {
            finished = true;
            log.println("Игра завершена победой игрока!");
            return "Вы выиграли! Загаданное слово: " + answer;
        }

        if (steps >= 6) {
            finished = true;
            log.println("Игра завершена проигрышем игрока!");
            return "Вы проиграли. Загаданное слово: " + answer;
           }

        return hint;
    }

    private String buildHint(String guessWord, String targetWord) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < guessWord.length(); i++) {
            if (targetWord.indexOf(guessWord.charAt(i)) != -1) {
                if (targetWord.charAt(i) == guessWord.charAt(i)) {
                    result.append("+");
                } else {
                    result.append("^");
                }
            } else {
                result.append("-");
            }
        }

        return result.toString();
    }

    private String findSuggestion() {
        for (String word : dictionary.getWords()) {
            if (!history.containsKey(word) && isMatch(word)) {
                return word;
            }
        }

        return "Подходящих слов не найдено.";
    }

    private boolean isMatch(String word) {
        for (Map.Entry<String, String> entry : history.entrySet()) {
            String oldGuess = entry.getKey();
            String oldHint = entry.getValue();

            String wordHint = buildHint(oldGuess, word);

            if (!wordHint.equals(oldHint)) {
                return false;
            }
        }

        return true;
    }

    public boolean isFinished() {
        return finished;
    }
}
