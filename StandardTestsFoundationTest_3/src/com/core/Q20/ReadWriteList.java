package com.core.Q20;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @author manhkm
 * @created 14/2/2025
 * @project question-exam
 * @description: Tạo một Class hỗ trợ việc đọc file dữ liệu từ một Collection.
 * Đảm bảo tính đồng bộ trên Concurrency.
 */
public class ReadWriteList<T> {
    private final List<T> list = new ArrayList<>();
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    // Tạo khóa cho việc đọc:
    private final Lock readLock = lock.readLock();

    // Tạo khóa cho việc ghi:
    private final Lock writeLock = lock.writeLock();

    // Thêm phần từ (ghi - chỉ có 1 thread ghi)
    public void add(T value) {
        writeLock.lock();
        try {
            list.add(value);
        } finally {
            writeLock.unlock();
        }
    }

    // Đọc phần tử (nhiều thread có thể đọc cùng lúc)
    public T get(int index) {
        readLock.lock();
        try {
            return list.get(index);
        } finally {
            readLock.unlock();
        }
    }

    // Lấy kích thước danh sách (cũng có thể đọc đồng thời)
    public int size() {
        readLock.lock();
        try {
            return list.size();
        } finally {
            readLock.unlock();
        }
    }

    public List<T> printData() {
        try {
            readLock.lock();
            return list;
        } finally {
            readLock.unlock();
        }
    }
}
