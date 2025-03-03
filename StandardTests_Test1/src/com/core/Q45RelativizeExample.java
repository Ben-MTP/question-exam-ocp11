package com.core;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 27/2/2025
 * @project question-exam
 * @description:
 *
 * relativize(): Tính toán đường dẫn tương đối.
 * resolve(): Nối đường dẫn.
 * normalize(): Chuẩn hóa đường dẫn.
 * getParent(): Lấy thư mục cha.
 * getFileName(): Lấy tên file cuối cùng.
 * startsWith() / endsWith(): Kiểm tra phần đầu/cuối của đường dẫn.
 * toAbsolutePath(): Chuyển thành đường dẫn tuyệt đối.
 */
public class Q45RelativizeExample {
    public static void main(String[] args) {
        // Khai báo path 1:

        // Khai báo path 2:

        // Khai báo path 3, từ việc sử dụng p1 và p2:

        // In ra giá trị của p3:

        // executeWithExample1();

        // executeWithExample2();

        // executeWithExample3();

        // executeWithExample4();

        // executeWithExample5();

        // executeWithExample6();

        executeWithExample7();

    }

    /**
     * Path.toAbsolutePath()
     * Chuyển một Path tương đối thành tuyệt đối
     * Lấy theo tùy hệ điều hành -> đến module triển khai source code
     */
    private static void executeWithExample7() {
        // Path relativePath = Paths.get("docs/file.txt");
        Path relativePath = Paths.get("/docs/file.txt");    // Đường dẫn tuyệt đối ->
        Path absolutePath = relativePath.toAbsolutePath();
        System.out.println("AbsolutePath: " + absolutePath);
    }

    /**
     * startWith kiểm tra xem Path có bắt đầu bằng một chuỗi cụ thể hay không
     * endWith kiểm tra xem Path có kết thúc bằng một chuỗi cụ thể không
     */
    private static void executeWithExample6() {
        Path path = Paths.get("/home/user/docs/file.txt");
        System.out.println(path.startsWith("/home/user/"));
        System.out.println(path.endsWith("file.txt"));
    }

    /**
     * Path.getFileName()
     * Trả về tên file hoặc thư mục cuối cùng trong đường dẫn
     */
    private static void executeWithExample5() {
        Path filePath = Paths.get("/home/user/docs/file.txt");
        System.out.println(filePath.getFileName());
    }

    /**
     * Sử dụng Path.getParent() -> trả về thư mục cha của một đường dẫn
     */
    private static void executeWithExample4() {
        Path filePath = Paths.get("/home/user/docs/file.txt");
        Path parentPath = filePath.getParent();
        System.out.println("ParentPath: " + parentPath);
    }

    /**
     * Chuẩn hóa đường dẫn bằng cách loại bỏ các thành phần dư thừa như:
     * . - chỉ mục hiện tại
     * .. - thư mục cha
     */
    private static void executeWithExample3() {
        Path path = Paths.get("/home/user/docs/../music/./song.mp3");
        Path normalizedPath = path.normalize();
        System.out.println(normalizedPath);
    }

    /**
     * TODO:
     * Path.resolve() dùng để nối (append) một đường dẫn khác vòa đường dẫn hiên tại
     */
    private static void executeWithExample2() {
        Path basePath = Paths.get("/home/user");
        Path fullPath = basePath.resolve("docs/file.txt");
        System.out.println(fullPath);
    }

    private static void executeWithExample1() {
        Path path1 = Paths.get("/home/user/docs");
        Path path2 = Paths.get("/home/user/music");

        /**
         * TODO: Đường dẫn tương đối từ path1 đến path2
         * path1 lùi 1 bước, rồi mới tiến vào path2
         * / đầu tiên là tuyệt đối
         * không chứa / là tương đối
         * Nếu /a relativePath b -> /a/b
         */
        Path relativePath = path1.relativize(path2);
        System.out.println("Relative Path: " + relativePath);
    }
}
