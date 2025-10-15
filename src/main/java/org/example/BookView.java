package org.example;

import java.util.List;

public class BookView {
    public void displayMenu() {
        System.out.println("\n========== МЕНЮ ==========");
        System.out.println("1. Отримати список книг автора");
        System.out.println("2. Отримати список книг видавництва");
        System.out.println("3. Отримати книги, видані пізніше за рік");
        System.out.println("4. Відсортувати за видавництвами");
        System.out.println("5. Вивести всі книги");
        System.out.println("0. Вихід");
        System.out.println("========================\n");
    }

    public void displayBooks(List<Book> books, String title) {
        System.out.println("\n" + title);
        if (books.isEmpty()) {
            System.out.println("Книги не знайдені!");
            return;
        }
        System.out.println("─".repeat(120));
        books.forEach(System.out::println);
        System.out.println("─".repeat(120));
        System.out.println("Знайдено: " + books.size() + " книг(и)");
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}