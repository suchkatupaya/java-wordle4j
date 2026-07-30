package ru.yandex.practicum;

public class DictionaryFileNotFoundException extends WordleProgramException {
    public DictionaryFileNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}