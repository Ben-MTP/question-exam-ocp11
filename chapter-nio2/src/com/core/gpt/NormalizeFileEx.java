package com.core.gpt;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 *
 * Paths.get() có thể tạo đường dẫn tương đối hoặc tuyệt đối.
 * Các thao tác như nối (resolve), lấy phần tử (getName), hoặc chuẩn hóa đường dẫn (normalize) rất hữu ích:
 * Vì nó không phụ thuộc vào OS
 * Windows -> \
 * Linux -> /
 */
public class NormalizeFileEx {
    public static void main(String[] args) {
        Path basePath = Paths.get("/home/user");
        Path fullPath = basePath.resolve("documents/file.txt");
        System.out.println("Full path: " + fullPath.normalize());
    }

}
