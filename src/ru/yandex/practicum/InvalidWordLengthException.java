package ru.yandex.practicum;

public class InvalidWordLengthException extends WordleGameException {
    public InvalidWordLengthException() {
        super("Слово должно состоять из 5 букв.");
    }
}