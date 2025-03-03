package com.core.notifythreadpool;

import java.util.Random;
import java.util.function.Supplier;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public class ThreadStart extends NotifyingThread {

    Supplier<Object> supplier;
    VoidSupplier supplierVoid;
    String supplierMode = "object";
    Thread t;

    // Hàm khởi tạo:
    public ThreadStart(Supplier<Object> func) {
        t = new Thread(this, func.getClass().getName() + new Random().nextInt());
        supplier = func;
        supplierMode = "object";
    }

    public ThreadStart(VoidSupplier func) {
        t = new Thread(this, func.getClass().getName() + new Random().nextInt());
        supplierVoid = func;
        supplierMode = "void";
    }

    @Override
    public void doRun() {
        try {
            if (supplierMode.equals("object")) {
                supplier.get();
            } else {
                supplierVoid.get();
            }
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Override
    public void startThread() {
        t.start();
    }

    @Override
    public Thread getThread() {
        return t;
    }
}
