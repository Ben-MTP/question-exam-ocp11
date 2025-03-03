package com.core.notifythreadpool;

/**
 * @author manhkm
 * @created 21/2/2025
 * @project question-exam
 * @description:
 */
public interface ThreadCompleteListener {
    void notifyOfThreadComplete(final Runnable thread);
}
