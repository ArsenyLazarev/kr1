package org.example;

import java.util.*;
import java.io.*;

public class Main {
    private static List<Hotel> hotels = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Система управления отелями ===");

        loadHotelsFromFile("hotel.txt");

        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = getIntInput("Выберите пункт меню: ");

            switch (choice) {
                case 1:
                    displayAllHotelsSorted();
                    break;
                case 2:
                    searchHotelsByCity();
                    break;
                case 3:
                    searchCitiesByHotelName();
                    break;
                case 4:
                    addNewHotel();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Выход из программы...");
                    break;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }

        scanner.close();
    }

    private static void loadHotelsFromFile(String filename) {
        System.out.println("Загрузка данных из файла " + filename + "...");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int loadedCount = 0;

            while ((line = reader.readLine()) != null) {
                String city = line.trim();

                String hotelLine = reader.readLine();
                if (hotelLine != null) {
                    String[] parts = hotelLine.split(" ");
                    if (parts.length >= 2) {
                        try {
                            StringBuilder hotelName = new StringBuilder();
                            for (int i = 0; i < parts.length - 1; i++) {
                                if (i > 0) hotelName.append(" ");
                                hotelName.append(parts[i]);
                            }

                            int stars = Integer.parseInt(parts[parts.length - 1]);
                            hotels.add(new Hotel(city, hotelName.toString(), stars));
                            loadedCount++;

                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка формата звезд для отеля в городе " + city);
                        }
                    }
                }
            }

            System.out.println("Успешно загружено отелей: " + loadedCount);

        } catch (FileNotFoundException e) {
            System.out.println("Файл " + filename + " не найден! Создайте файл или добавьте отели вручную.");
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Главное меню ===");
        System.out.println("1. Показать все отели (сортировка по городам и звездам)");
        System.out.println("2. Найти отели по городу");
        System.out.println("3. Найти города по названию отеля");
        System.out.println("4. Добавить новый отель");
        System.out.println("0. Выход");
        System.out.println("====================");
    }

    private static void displayAllHotelsSorted() {
        System.out.println("\n=== Все отели (сортировка по городам и убыванию звезд) ===");

        if (hotels.isEmpty()) {
            System.out.println("Список отелей пуст!");
            return;
        }

        List<Hotel> sortedHotels = new ArrayList<>(hotels);
        sortedHotels.sort(new CityAndStarsComparator());

        String currentCity = "";
        for (Hotel hotel : sortedHotels) {
            if (!hotel.getCity().equals(currentCity)) {
                currentCity = hotel.getCity();
                System.out.println("\n--- " + currentCity + " ---");
            }
            System.out.println("  ★ " + hotel.getStars() + " - " + hotel.getName());
        }
    }

    private static void searchHotelsByCity() {
        System.out.print("\nВведите название города: ");
        String city = scanner.nextLine().trim();

        if (city.isEmpty()) {
            System.out.println("Название города не может быть пустым!");
            return;
        }

        System.out.println("\n=== Отели в городе '" + city + "' ===");

        List<Hotel> cityHotels = new ArrayList<>();
        for (Hotel hotel : hotels) {
            if (hotel.getCity().equalsIgnoreCase(city)) {
                cityHotels.add(hotel);
            }
        }

        cityHotels.sort(new StarsComparator());

        if (cityHotels.isEmpty()) {
            System.out.println("Отелей в городе '" + city + "' не найдено.");
        } else {
            for (Hotel hotel : cityHotels) {
                System.out.println("★ " + hotel.getStars() + " - " + hotel.getName());
            }
        }
    }

    private static void searchCitiesByHotelName() {
        System.out.print("\nВведите название отеля: ");
        String hotelName = scanner.nextLine().trim();

        if (hotelName.isEmpty()) {
            System.out.println("Название отеля не может быть пустым!");
            return;
        }

        System.out.println("\n=== Города с отелем '" + hotelName + "' ===");

        Set<String> cities = new TreeSet<>();
        for (Hotel hotel : hotels) {
            if (hotel.getName().equalsIgnoreCase(hotelName)) {
                cities.add(hotel.getCity());
            }
        }

        if (cities.isEmpty()) {
            System.out.println("Отель с названием '" + hotelName + "' не найден.");
        } else {
            cities.forEach(System.out::println);
        }
    }

    private static void addNewHotel() {
        System.out.println("\n=== Добавление нового отеля ===");

        System.out.print("Введите город: ");
        String city = scanner.nextLine().trim();

        System.out.print("Введите название отеля: ");
        String name = scanner.nextLine().trim();

        int stars = getIntInput("Введите количество звезд (2, 3, 4, 5): ");

        if (stars < 1 || stars > 5) {
            System.out.println("Некорректное количество звезд! Допустимо от 1 до 5.");
            return;
        }

        Hotel newHotel = new Hotel(city, name, stars);
        hotels.add(newHotel);

        System.out.println("Отель успешно добавлен!");
        System.out.println(newHotel);
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }
}