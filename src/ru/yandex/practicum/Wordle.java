package ru.yandex.practicum;

import java.io.IOException;
import java.util.Scanner;
import java.io.PrintWriter;

/*
в главном классе нам нужно:
    создать лог-файл (он должен передаваться во все классы)
    создать загрузчик словарей WordleDictionaryLoader
    загрузить словарь WordleDictionary с помощью класса WordleDictionaryLoader
    затем создать игру WordleGame и передать ей словарь
    вызвать игровой метод в котором в цикле опрашивать пользователя и передавать информацию в игру
    вывести состояние игры и конечный результат
 */
public class Wordle {

    public static void main(String[] args) {
        try (PrintWriter log = new PrintWriter("wordle.log")) {
            log.println("Программа запущена.");

            try (Scanner scanner = new Scanner(System.in)) {
                WordleDictionaryLoader loader = new WordleDictionaryLoader(log);
                WordleDictionary dictionary = loader.getWordsList();
                WordleGame game = new WordleGame(dictionary, log);

                while (!game.isFinished()) {
                    String guessWord = scanner.nextLine();

                    try {
                        String gameMessage = game.processGuess(guessWord);
                        System.out.println(gameMessage);
                        log.println(String.format(
                                "Ввод игрока: %s | Ответ игры: %s",
                                guessWord,
                                gameMessage
                        ));
                    } catch (WordleGameException exc) {
                        System.out.println(exc.getMessage());
                        log.println("Игровая ошибка: " + exc.getMessage());
                    }
                }

                log.println("Программа завершена без проблем.");

            } catch (WordleProgramException exc) {
                System.out.println(exc.getMessage());
                log.println("Ошибка программы: " + exc.getMessage());
            } catch (IOException e) {
                System.out.println("Ошибка ввода-вывода: " + e.getMessage());
                log.println("IOException: " + e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("Внутренняя ошибка программы.");
                log.println("RuntimeException: " + e.getMessage());
            }
        } catch (IOException exc) {
             System.out.println("Не удалось создать лог.");
        }
    }
}
