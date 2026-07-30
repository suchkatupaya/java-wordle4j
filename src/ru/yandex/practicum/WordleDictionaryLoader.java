package ru.yandex.practicum;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/*
этот класс содержит в себе всю рутину по работе с файлами словарей и с кодировками
    ему нужны методы по загрузке списка слов из файла по имени файла
    на выходе должен быть класс WordleDictionary
 */
public class WordleDictionaryLoader {

    private static final String DEFAULT_DICTIONARY_FILE_NAME = "words_ru.txt";
    private static final int WORD_LENGTH = 5;

    private final PrintWriter log;
    private final String fileName;

    public WordleDictionaryLoader(PrintWriter log) {
        this(log, DEFAULT_DICTIONARY_FILE_NAME);
    }

    public WordleDictionaryLoader(PrintWriter log, String fileName) {
        this.log = log;
        this.fileName = fileName;
    }

    public WordleDictionary getWordsList() throws WordleProgramException, IOException {
        List<String> words = new ArrayList<>();

        log.println("Начало загрузки словаря");

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName, StandardCharsets.UTF_8))) {
            String word;
            while ((word = bufferedReader.readLine()) != null) {
                word = word.toLowerCase().replace("ё", "е");
                if (word.length() == WORD_LENGTH) {
                    words.add(word);
                }
            }
        } catch (FileNotFoundException exc) {
            throw new DictionaryFileNotFoundException("Файл словаря не найден.", exc);
        }

        if (words.isEmpty()) {
            throw new EmptyDictionaryException();
        }

        log.println("Словарь успешно загружен.");
        return new WordleDictionary(words);
    }
}
