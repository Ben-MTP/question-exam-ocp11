Chapter 6: Modular Applications
OCP EXAM OBJECTIVES COVERED IN THIS CHAPTER:
1. Migration to a Modular Application

- Migrate the application developed using a Java version prior to SE 9 to SE 11 including top-down and bottom-up migration, splitting a Java SE 8 application into modules for migration
- Use jdeps to determine dependencies and identify ways to address the cyclic dependencies

2. Services in a Modular Application
- Describe the components of Services including directives
- Design a service type, load services using ServiceLoader, check for dependencies of the services including consumer and provider modules

----

### **Nội dung chính của Chapter 6: Modular Applications**  
Chương này tập trung vào việc xây dựng và chuyển đổi các ứng dụng Java thành hệ thống module, một tính năng quan trọng được giới thiệu từ Java 9. Mục tiêu chính là giúp bạn hiểu cách tổ chức mã nguồn theo mô hình module, sử dụng công cụ hỗ trợ, và tận dụng các dịch vụ trong môi trường modular.  

---

## **1. Migration to a Modular Application (Chuyển đổi ứng dụng sang mô hình module)**  
Trong phần này, bạn sẽ học cách chuyển một ứng dụng Java cũ (trước Java 9) sang hệ thống module trong Java 11. Có hai phương pháp chính:  
### **a) Top-down và Bottom-up migration (Di chuyển từ trên xuống & từ dưới lên)**  
- **Top-down migration**: Bắt đầu bằng cách định nghĩa module cho toàn bộ ứng dụng, sau đó chia nhỏ và tinh chỉnh dần các thành phần.  
- **Bottom-up migration**: Từng phần nhỏ của ứng dụng sẽ được tách thành module trước, sau đó mới xây dựng tổng thể.  
- Trong quá trình này, bạn cần xác định module nào có thể đứng độc lập, module nào phụ thuộc vào module khác.  

### **b) Chia một ứng dụng Java SE 8 thành module**  
- Khi di chuyển từ Java 8 lên Java 11, một ứng dụng nguyên khối (monolithic) cần được chia thành nhiều module.  
- Việc chia module giúp tăng tính bảo mật, dễ bảo trì và cải thiện hiệu suất.  

### **c) Dùng jdeps để phân tích dependencies (phụ thuộc)**  
- **jdeps** là công cụ giúp xác định các package, class mà module hiện tại phụ thuộc.  
- Khi chuyển đổi ứng dụng cũ sang module, có thể xuất hiện vấn đề vòng lặp dependency (cyclic dependency), và jdeps giúp tìm cách khắc phục chúng.  
- Ví dụ lệnh:  
  ```sh
  jdeps --module-path mods --recursive myapp.jar
  ```  
  sẽ hiển thị tất cả các module và dependencies của ứng dụng.  

---

## **2. Services in a Modular Application (Dịch vụ trong ứng dụng module hóa)**  
Java Module System hỗ trợ cơ chế **Service Provider Interface (SPI)** để các module có thể tương tác mà không cần phụ thuộc chặt chẽ vào nhau.  

### **a) Các thành phần của Services và các directive quan trọng**  
Một service trong Java module bao gồm:  
- **Service Interface**: Xác định chức năng chung mà các service provider cần cung cấp.  
- **Service Provider**: Cung cấp một hoặc nhiều triển khai cụ thể cho service interface.  
- **Service Consumer**: Module sử dụng service thông qua interface mà không cần biết chi tiết của provider.  

Các directive quan trọng trong `module-info.java`:  
- `provides ... with ...`: Định nghĩa module cung cấp một service.  
- `uses ...`: Xác định module sử dụng service.  
- `exports`: Cho phép module khác truy cập package của module hiện tại.  
- `requires`: Xác định module mà module hiện tại phụ thuộc vào.  

Ví dụ:  
```java
module com.example.provider {
    provides com.example.MyService with com.example.impl.MyServiceImpl;
}
module com.example.consumer {
    requires com.example.provider;
    uses com.example.MyService;
}
```

### **b) Dùng ServiceLoader để tải service**  
- `ServiceLoader` cho phép tìm kiếm và tải các service tại runtime, giúp code linh hoạt và mở rộng dễ dàng.  
- Ví dụ cách sử dụng `ServiceLoader`:  
  ```java
  ServiceLoader<MyService> loader = ServiceLoader.load(MyService.class);
  for (MyService service : loader) {
      service.execute();
  }
  ```  
  - `ServiceLoader.load(MyService.class)`: Tải tất cả các implement của `MyService`.  
  - Giúp module consumer không cần biết chính xác class nào triển khai `MyService`.  

### **c) Kiểm tra dependencies giữa consumer và provider**  
- Dùng `jdeps` để kiểm tra module nào phụ thuộc vào module nào.  
- Đảm bảo rằng module provider được khai báo chính xác trong `module-info.java`.  

---

## **Tóm tắt**  
Chapter 6 giúp bạn hiểu rõ cách chuyển đổi ứng dụng Java cũ sang mô hình module và tận dụng hệ thống **Service Provider** để xây dựng ứng dụng linh hoạt, dễ bảo trì. Các điểm chính bao gồm:  
1. **Migration**: Chuyển ứng dụng Java SE 8 sang Java 11 bằng cách chia module, sử dụng `jdeps` để kiểm tra dependency.  
2. **Services**: Hiểu và sử dụng Service Provider Interface (SPI), dùng `ServiceLoader` để tải service mà không cần liên kết chặt chẽ giữa consumer và provider.  

---

Bạn có cần giải thích thêm phần nào không? 🚀