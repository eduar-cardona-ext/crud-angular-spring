package com.loiane.shared.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.loiane.course.dto.LessonDTO;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class ValidLessonCollectionValidatorTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Should accept valid lesson collection")
    void testValidLessonCollection() {
        List<LessonDTO> lessons = List.of(
                new LessonDTO(1, "Introduction to Spring", "abcdefgh123"));
        TestClass testObj = new TestClass(lessons);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should accept lesson collection with multiple valid lessons")
    void testMultipleValidLessons() {
        List<LessonDTO> lessons = List.of(
                new LessonDTO(1, "Introduction to Spring", "abcdefgh123"),
                new LessonDTO(2, "Spring Boot Basics", "xyz123abc45"));
        TestClass testObj = new TestClass(lessons);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertTrue(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject empty lesson collection")
    void testEmptyLessonCollection() {
        List<LessonDTO> lessons = new ArrayList<>();
        TestClass testObj = new TestClass(lessons);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject null lesson collection")
    void testNullLessonCollection() {
        TestClass testObj = new TestClass(null);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject lesson with short name")
    void testLessonWithShortName() {
        List<LessonDTO> lessons = List.of(
                new LessonDTO(1, "Hi", "abcdefgh123"));
        TestClass testObj = new TestClass(lessons);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject lesson with short YouTube URL")
    void testLessonWithShortYoutubeUrl() {
        List<LessonDTO> lessons = List.of(
                new LessonDTO(1, "Introduction to Spring", "short"));
        TestClass testObj = new TestClass(lessons);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject lesson with empty name")
    void testLessonWithEmptyName() {
        List<LessonDTO> lessons = List.of(
                new LessonDTO(1, "", "abcdefgh123"));
        TestClass testObj = new TestClass(lessons);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    @Test
    @DisplayName("Should reject lesson with empty YouTube URL")
    void testLessonWithEmptyYoutubeUrl() {
        List<LessonDTO> lessons = List.of(
                new LessonDTO(1, "Introduction to Spring", ""));
        TestClass testObj = new TestClass(lessons);
        Set<ConstraintViolation<TestClass>> violations = validator.validate(testObj);
        assertFalse(violations.isEmpty());
    }

    private static class TestClass {
        @ValidLessonCollection
        private final List<LessonDTO> lessons;

        public TestClass(List<LessonDTO> lessons) {
            this.lessons = lessons;
        }
    }
}
