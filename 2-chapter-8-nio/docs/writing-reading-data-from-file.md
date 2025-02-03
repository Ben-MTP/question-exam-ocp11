Lỗi `java.io.EOFException` xảy ra khi luồng dữ liệu đến cuối file mà bạn vẫn cố đọc thêm dữ liệu. Trong trường hợp này, bạn đang sử dụng `ObjectInputStream` để đọc đối tượng từ file, và vòng lặp `while (true)` không biết khi nào kết thúc.

### Giải pháp 1: Kiểm tra EOF bằng cách xử lý ngoại lệ
`EOFException` là ngoại lệ được ném ra khi đạt đến cuối file. Bạn có thể bắt ngoại lệ này để kết thúc vòng lặp:

```java
private static List<Gorilla> readFromFile(File dataFile) {
    var gorillas = new ArrayList<Gorilla>();
    try (var in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(dataFile)))) {
        while (true) {
            try {
                var object = in.readObject();
                if (object instanceof Gorilla) {
                    gorillas.add((Gorilla) object);
                }
            } catch (EOFException e) {
                break; // Kết thúc đọc file
            }
        }
    } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
    }

    return gorillas;
}
```

### Giải pháp 2: Sử dụng cờ kiểm tra trạng thái đọc
Một cách khác là lưu trữ thông tin về số lượng đối tượng được ghi vào file và dừng lại khi đọc hết các đối tượng đó. Cách này yêu cầu bạn phải thay đổi cách ghi dữ liệu vào file, ví dụ:

#### Phần ghi dữ liệu:
```java
private static void writeToFile(File dataFile, List<Gorilla> gorillas) {
    try (var out = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(dataFile)))) {
        out.writeInt(gorillas.size()); // Ghi số lượng object
        for (Gorilla gorilla : gorillas) {
            out.writeObject(gorilla);
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
}
```

#### Phần đọc dữ liệu:
```java
private static List<Gorilla> readFromFile(File dataFile) {
    var gorillas = new ArrayList<Gorilla>();
    try (var in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(dataFile)))) {
        int count = in.readInt(); // Đọc số lượng object
        for (int i = 0; i < count; i++) {
            var object = in.readObject();
            if (object instanceof Gorilla) {
                gorillas.add((Gorilla) object);
            }
        }
    } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
    }

    return gorillas;
}
```

### Giải pháp 3: Kiểm tra trạng thái sẵn sàng của InputStream
`ObjectInputStream` không cung cấp cách trực tiếp để kiểm tra trạng thái EOF. Tuy nhiên, bạn có thể sử dụng `available()` từ `FileInputStream`, nhưng đây không phải là phương pháp chính xác vì nó phụ thuộc vào cách thực hiện cụ thể của hệ điều hành.

---

Trong hầu hết các trường hợp, **giải pháp 1** là dễ triển khai nhất và phù hợp nếu bạn không muốn thay đổi logic ghi file. Nếu bạn có quyền kiểm soát cả quá trình ghi và đọc dữ liệu, thì **giải pháp 2** là tối ưu hơn, vì nó rõ ràng và hiệu quả hơn.