package com.parsing.counter;


import java.io.BufferedReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final String FILE_PATH = "data/2.csv";
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(FILE_PATH), Charset.forName("Windows-1251"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;


                String[] columns = line.split(";");

                if (columns.length < 2) {
                    System.out.println("Пропущена строка: " + line);
                    continue;
                }

                String productName = normalizeProductName(columns[0]);
                int quantity = Integer.parseInt(columns[1].trim());


                map.put(productName, map.getOrDefault(productName, 0) + quantity);
            }

        } catch (Exception e) {
            e.printStackTrace();

        }

        //Вывод всех товаров для проверки
        System.out.println("Все товары в базе");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " шт.");
        }
        System.out.println("Всего уникальных товаров: " + map.size());

        //Поиск

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Введите название товара: ");
            String searchName = scanner.nextLine().toLowerCase().trim();
            if (searchName.isEmpty()) break;
            int count = 0;
            boolean found = false;


            for (Map.Entry<String, Integer> entry : map.entrySet()) {
           /* String normalizeKey = entry.getKey().toLowerCase()
                    .replaceAll("[\"']", "")
                    .replaceAll("-\\s", "-")
                    .replaceAll("\\s-", "-")
                    .replaceAll("\\s", "-")
                    .replaceAll("\\s{2,}", "")
                    .replaceAll("изделие-", "");*/


                if (entry.getKey().contains(searchName)) {
                    System.out.println(entry.getKey() + " → " + entry.getValue() + " шт.");
                    count += entry.getValue();
                    found = true;


                }


            }

            if (found) {
                System.out.println("Всего " + searchName + " - " + count + " шт.");

            } else {
                System.out.println("Товар \"" + searchName + "\" не найден");
            }


        }
        scanner.close();


    }

    private static String normalizeProductName(String name) {
        if (name == null) return "";
        return name.toLowerCase()
                .replace("\uFEFF", "")  // удаляем BOM
                .replaceAll("[\"']", "")           // убираем кавычки
                .replaceAll("\\s+", " ")           // пробелы → один пробел
                .trim()                                             // убираем пробелы по краям
                .replaceAll("\\s*-\\s*", "-")      // пробелы вокруг дефиса → дефис
                .replaceAll("-+", "-")             // много дефисов → один
                .replaceAll("^изделие-?", "")      // убираем "изделие" в начале
                .trim();
    }


}


