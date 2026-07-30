package ru.yandex.practicum;

public class EmptyDictionaryException extends WordleProgramException {
    public EmptyDictionaryException() {
        super("Словарь пуст.");
    }
}
