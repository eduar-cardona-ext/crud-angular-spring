package com.loiane.shared.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.loiane.course.enums.Category;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class ValueOfEnumValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should accept valid enum values")
    void testValidEnumValues() {
        TestClass testObj = new TestClass("Front-end");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());

        testObj = new TestClass("Back-end");
        violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject invalid enum values")
    void testInvalidEnumValues() {
        TestClass testObj = new TestClass("Invalid-Category");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());

        testObj = new TestClass("frontend");
        violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());

        testObj = new TestClass("");
        violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept null values")
    void testNullValues() {
        TestClass testObj = new TestClass(null);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());
    }

    private static class TestClass {
        @ValueOfEnum(enumClass = Category.class)
        private final String category;

        public TestClass(String category) {
            this.category = category;
        }
    }
}
