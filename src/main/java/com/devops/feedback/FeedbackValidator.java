
package com.devops.feedback;

public class FeedbackValidator {

    public static boolean isValid(String name, String feedback) {
    return name != null
            && !name.isBlank()
            && feedback != null
            && feedback.trim().length() >= 5;
    }
}
