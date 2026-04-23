package ru.yandex.practicum;

public class WordNotFoundInDictionaryException extends WordleGameException {
    public WordNotFoundInDictionaryException() {
        super("Такого слова нет в словаре");
    }
}
