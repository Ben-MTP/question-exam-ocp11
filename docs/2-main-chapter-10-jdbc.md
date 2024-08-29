Chapter 10	JDBC
+ Database Applications with JDBC
 Connect to databases using JDBC URLs and DriverManager
 Use PreparedStatement to perform CRUD operations
 Use PreparedStatement and CallableStatement APIs to perform database operations
 
Chương 10 của kỳ thi OCP Java 11 tập trung vào **JDBC (Java Database Connectivity)**, một API mạnh mẽ được sử dụng để tương tác với cơ sở dữ liệu trong Java. Đây là một phần rất quan trọng để xây dựng các ứng dụng Java có thể giao tiếp với cơ sở dữ liệu. Dưới đây là giải thích chi tiết về các khái niệm chính trong chương này.

### 1. **Database Applications with JDBC**

JDBC cho phép bạn kết nối với các cơ sở dữ liệu, thực thi các câu lệnh SQL, và xử lý dữ liệu trả về từ cơ sở dữ liệu trong ứng dụng Java.

#### **Connect to Databases using JDBC URLs and DriverManager**
- **JDBC URL**: Một URL JDBC xác định cơ sở dữ liệu bạn muốn kết nối. URL này bao gồm tên của driver JDBC, địa chỉ của cơ sở dữ liệu, và các thông tin cấu hình khác. Cấu trúc của một URL JDBC thường như sau:
  ```
  jdbc:<database_type>://<host>:<port>/<database_name>
  ```
  Ví dụ: Kết nối với MySQL:
  ```java
  String url = "jdbc:mysql://localhost:3306/mydatabase";
  String username = "root";
  String password = "password";
  ```

- **DriverManager**: `DriverManager` là một lớp trong JDBC dùng để quản lý các driver kết nối với cơ sở dữ liệu. Phương thức `getConnection()` của lớp này sẽ trả về một đối tượng `Connection`, giúp bạn kết nối với cơ sở dữ liệu.
  
  **Ví dụ:**
  ```java
  try (Connection conn = DriverManager.getConnection(url, username, password)) {
      if (conn != null) {
          System.out.println("Connected to the database!");
      }
  } catch (SQLException e) {
      e.printStackTrace();
  }
  ```

### 2. **Use PreparedStatement to Perform CRUD Operations**

`PreparedStatement` là một interface trong JDBC dùng để thực hiện các thao tác C.R.U.D (Create, Read, Update, Delete) với cơ sở dữ liệu. Nó giúp bạn chuẩn bị các câu lệnh SQL có tham số, tăng tính bảo mật và hiệu năng so với `Statement`.

- **Create (INSERT)**:
  ```java
  String insertSQL = "INSERT INTO employees (name, role) VALUES (?, ?)";
  try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
      pstmt.setString(1, "John Doe");
      pstmt.setString(2, "Developer");
      int rowsInserted = pstmt.executeUpdate();
      System.out.println("Rows inserted: " + rowsInserted);
  }
  ```

- **Read (SELECT)**:
  ```java
  String selectSQL = "SELECT * FROM employees WHERE role = ?";
  try (PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {
      pstmt.setString(1, "Developer");
      ResultSet rs = pstmt.executeQuery();
      while (rs.next()) {
          System.out.println(rs.getString("name"));
      }
  }
  ```

- **Update (UPDATE)**:
  ```java
  String updateSQL = "UPDATE employees SET role = ? WHERE name = ?";
  try (PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {
      pstmt.setString(1, "Senior Developer");
      pstmt.setString(2, "John Doe");
      int rowsUpdated = pstmt.executeUpdate();
      System.out.println("Rows updated: " + rowsUpdated);
  }
  ```

- **Delete (DELETE)**:
  ```java
  String deleteSQL = "DELETE FROM employees WHERE name = ?";
  try (PreparedStatement pstmt = conn.prepareStatement(deleteSQL)) {
      pstmt.setString(1, "John Doe");
      int rowsDeleted = pstmt.executeUpdate();
      System.out.println("Rows deleted: " + rowsDeleted);
  }
  ```

### 3. **Use PreparedStatement and CallableStatement APIs to Perform Database Operations**

- **PreparedStatement**:
  - `PreparedStatement` được sử dụng để thực hiện các câu lệnh SQL với tham số. Nó là lựa chọn tốt hơn `Statement` khi bạn cần chạy các câu lệnh SQL nhiều lần với các tham số khác nhau.
  - **Ví dụ**: Đã đề cập ở phần trên.

- **CallableStatement**:
  - `CallableStatement` là một interface được sử dụng để gọi các stored procedures (thủ tục lưu trữ) từ cơ sở dữ liệu. Stored procedures là các đoạn mã SQL được lưu trữ sẵn trong cơ sở dữ liệu, giúp thực thi các tác vụ phức tạp mà không cần phải gửi nhiều câu lệnh SQL từ ứng dụng.
  
  **Ví dụ về CallableStatement**:
  ```java
  String callSQL = "{call increase_salary(?, ?)}";
  try (CallableStatement cstmt = conn.prepareCall(callSQL)) {
      cstmt.setInt(1, 1000);  // Tăng lương lên 1000
      cstmt.setInt(2, 1);  // Cho nhân viên có ID là 1
      cstmt.execute();
  }
  ```

### Tổng Kết
- **JDBC** là cầu nối giữa ứng dụng Java và cơ sở dữ liệu, cho phép thực hiện các thao tác như kết nối, truy vấn, và cập nhật dữ liệu.
- **PreparedStatement** tăng cường tính bảo mật và hiệu năng so với `Statement`, giúp thực thi các câu lệnh SQL có tham số.
- **CallableStatement** cho phép gọi các stored procedures từ cơ sở dữ liệu, thực thi các tác vụ phức tạp một cách hiệu quả.

Những ví dụ trên minh họa các thao tác cơ bản với JDBC, giúp bạn hiểu rõ hơn về cách sử dụng JDBC để tương tác với cơ sở dữ liệu trong Java.