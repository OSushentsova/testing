package ru.courses;

import java.io.BufferedReader;
import java.io.InputStreamReader;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК ТЕСТОВ ЧЕРЕЗ MAVEN ===\n");

        try {
            String mvnPath = "C:\\apache-maven-3.9.12\\bin\\mvn.cmd";

            ProcessBuilder processBuilder = new ProcessBuilder(
                    mvnPath, "clean", "test"
            );

            // Объединяем stdout и stderr
            processBuilder.redirectErrorStream(true);

            // Запускаем процесс
            Process process = processBuilder.start();

            // Читаем вывод
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            int exitCode = process.waitFor();
            System.out.println("\nMaven завершился с кодом: " + exitCode);

            if (exitCode == 0) {
                System.out.println("✓ Все тесты успешно пройдены!");
            } else {
                System.out.println("✗ Некоторые тесты провалены!");
            }

        } catch (Exception e) {
            System.err.println("Ошибка при запуске Maven: " + e.getMessage());
        }
    }
}
