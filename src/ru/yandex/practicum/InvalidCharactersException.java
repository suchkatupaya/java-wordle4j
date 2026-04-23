package ru.yandex.practicum;

public class InvalidCharactersException extends WordleGameException {
    public InvalidCharactersException() {
        super("Можно вводить только русские буквы.");
    }
}
