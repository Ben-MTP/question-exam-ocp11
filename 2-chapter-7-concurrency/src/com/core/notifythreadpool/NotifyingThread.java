package com.core.notifythreadpool;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public abstract class NotifyingThread implements Runnable {

    // Tạo một tập các Listener để lắng nghe các thread:
    private final Set<ThreadCompleteListener> listeners = new CopyOnWriteArraySet<>();

    // Thêm một listener để quản lý:
    public final void addListener(final ThreadCompleteListener listener) {
        listeners.add(listener);
    }

    // Loại bỏ ra một listener:
    public final void removeListener(final ThreadCompleteListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        for (ThreadCompleteListener listener : listeners) {
            listener.notifyOfThreadComplete(this);
        }
    }

    @Override
    public void run() {
        try {
            doRun();
        } finally {
            notifyListeners();
        }
    }

    public abstract void doRun();

    public abstract void startThread();

    public abstract Thread getThread();
}
