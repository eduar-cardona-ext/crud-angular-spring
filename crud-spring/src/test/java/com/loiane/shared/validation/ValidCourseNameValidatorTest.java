package com.loiane.shared.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class ValidCourseNameValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should accept valid course names")
    void testValidCourseNames() {
        TestClass testObj = new TestClass("Spring Boot Fundamentals");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());

        testObj = new TestClass("Angular 17 - Complete Guide");
        violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());

        testObj = new TestClass("Java & Spring Framework");
        violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject course names with invalid characters")
    void testInvalidCharacters() {
        TestClass testObj = new TestClass("Course@Name!");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());

        testObj = new TestClass("Course$Name%");
        violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject course names with excessive special characters")
    void testExcessiveSpecialCharacters() {
        TestClass testObj = new TestClass("Course---Name");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject course names with excessive spaces")
    void testExcessiveSpaces() {
        TestClass testObj = new TestClass("Course   Name");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject course names with inappropriate words")
    void testInappropriateWords() {
        TestClass testObj = new TestClass("Test Course");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());

        testObj = new TestClass("Lorem Ipsum Course");
        violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());

        testObj = new TestClass("Dummy Data");
        violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject course names that are only numbers")
    void testOnlyNumbers() {
        TestClass testObj = new TestClass("12345");
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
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
        @ValidCourseName
        private final String name;

        public TestClass(String name) {
            this.name = name;
        }
    }
}
