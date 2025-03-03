package com.core.Q44;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * @author manhkm
 * @created 10/2/2025
 * @project question-exam
 * @description:
 */
@Retention(RetentionPolicy.RUNTIME)
@interface Schedules {
    Schedule[] value();
}
