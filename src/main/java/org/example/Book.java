package org.example;

public record Book(String title, String author, String publisher, int year, int pages, double price) {
    @Override
    public String toString() {
        return String.format("%-30s | %-20s | %-20s | %d | %d стр. | %.2f грн.",
                title, author, publisher, year, pages, price);
    }
}
