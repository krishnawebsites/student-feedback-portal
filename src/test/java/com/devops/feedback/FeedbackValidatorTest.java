
package com.devops.feedback;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FeedbackValidatorTest {

    @Test
    void shouldAcceptValidFeedback() {
        assertTrue(
            FeedbackValidator.isValid("Krishna", "Good teaching")
        );
    }

    @Test
    void shouldRejectEmptyName() {
        assertFalse(
            FeedbackValidator.isValid("", "Good teaching")
        );
    }

    @Test
    void shouldRejectEmptyFeedback() {
        assertFalse(
            FeedbackValidator.isValid("Krishna", "")
        );
    }
    @Test
    void intentionalFailureTest() {
        assertTrue(false);
    } 
}
