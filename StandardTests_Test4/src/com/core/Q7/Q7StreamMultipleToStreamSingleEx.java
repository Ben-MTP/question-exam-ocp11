package com.core.Q7;

import java.util.Arrays;
import java.util.List;

/**
 * @author manhkm
 * @created 18/3/2025
 * @project StandardTests_Test4
 * @description: Chuyển đổi từ một Stream phức tạp thành một Stream đơn (phẳng)
 * Phân biệt giữa Map và FlatMap trong sử dụng với Stream.
 * + map(): để chuyển giữa một Optional của Object này sang Object khác
 * + flatMap(): để giúp chuyển Optional lồng bên trong một Optional khác sang một cấu trúc phẳng.
 */
public class Q7StreamMultipleToStreamSingleEx {
    public static void main(String[] args) {

        List<List<Book>> books = Arrays.asList(
                Arrays.asList(
                        new Book("Windmills of the Gods", 7.0),
                        new Book("Tell me your dreams", 9.0)),
                Arrays.asList(
                        new Book("There is a hippy on the highway", 5.0),
                        new Book("Easy come easy go", 5.0))
        );

        double d = books.stream()
                .flatMap(bs -> bs.stream())
                .mapToDouble(book -> book.getPrice())
                .sum();

        System.out.println(d);
    }

    private static class Book {
        private String title;
        private double price;

        public Book() {

        }

        public Book(String title, double price) {
            this.title = title;
            this.price = price;
        }

        double getPrice() {
            return price;
        }
    }
}
