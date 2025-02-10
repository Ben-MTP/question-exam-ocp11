package com.core.Q44;

import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 * @Repeatable là một standard annotation, cho phép một annotation có thể được áp dụng nhiều lần trên cùng một khai báo.
 * Yêu cầu: Annotation phải được liên kết với một Container Annotation.
 */
@Repeatable(Schedules.class)
@Retention(RetentionPolicy.RUNTIME)
@interface Schedule {
    String day();
}
