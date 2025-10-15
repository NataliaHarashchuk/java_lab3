package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookView view = new BookView();
        BookController controller = new BookController(view);


        boolean running = true;
        while (running) {
            view.displayMenu();
            System.out.print("Виберіть опцію: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Введіть автора: ");
                    String author = scanner.nextLine().trim();
                    controller.findBooksByAuthor(author);
                    break;
                case "2":
                    System.out.print("Введіть видавництво: ");
                    String publisher = scanner.nextLine().trim();
                    controller.findBooksByPublisher(publisher);
                    break;
                case "3":
                    System.out.print("Введіть рік (книги видані пізніше): ");
                    try {
                        int year = Integer.parseInt(scanner.nextLine().trim());
                        controller.findBooksAfterYear(year);
                    } catch (NumberFormatException e) {
                        view.displayMessage("Неправильний формат року! Введіть число.");
                    }
                    break;
                case "4":
                    controller.sortByPublisher();
                    break;
                case "5":
                    controller.displayAllBooks();
                    break;
                case "0":
                    view.displayMessage("До побачення!");
                    running = false;
                    break;
                default:
                    view.displayMessage("Неправильний вибір! Спробуйте ще раз.");
            }
        }
        scanner.close();
    }
}