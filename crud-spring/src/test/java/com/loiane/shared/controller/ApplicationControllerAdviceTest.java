package com.loiane.shared.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.loiane.exception.RecordNotFoundException;
import com.loiane.shared.controller.ApplicationControllerAdvice.ValidationErrorResponse;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.validation.metadata.ConstraintDescriptor;

class ApplicationControllerAdviceTest {

    private ApplicationControllerAdvice controllerAdvice;

    @BeforeEach
    void setUp() {
        controllerAdvice = new ApplicationControllerAdvice();
    }

    @Test
    @DisplayName("Should handle RecordNotFoundException and return error message")
    void testHandleNotFoundException() {
        RecordNotFoundException exception = new RecordNotFoundException(123L);

        String result = controllerAdvice.handleNotFoundException(exception);

        assertEquals("Could not find record 123", result);
    }

    @Test
    @DisplayName("Should handle MethodArgumentNotValidException and return validation errors")
    void testValidationError() {
        Object target = new Object();
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(target, "testObject");
        bindingResult.addError(new FieldError("testObject", "name", "Name is required"));
        bindingResult.addError(new FieldError("testObject", "category", "Category is required"));

        MethodArgumentNotValidException exception = new MethodArgumentNotValidException(null, bindingResult);

        ValidationErrorResponse response = controllerAdvice.validationError(exception);

        assertThat(response).isNotNull();
        assertEquals("Validation failed", response.message());
        assertThat(response.errors()).hasSize(2);
        assertThat(response.errors()).anyMatch(e -> e.field().equals("name") && e.message().equals("Name is required"));
        assertThat(response.errors()).anyMatch(e -> e.field().equals("category") && e.message().equals("Category is required"));
    }

    @Test
    @DisplayName("Should handle ConstraintViolationException and return validation errors")
    void testHandleConstraintViolationException() {
        Set<ConstraintViolation<?>> violations = new HashSet<>();
        violations.add(createMockViolation("name", "Name must not be blank"));
        violations.add(createMockViolation("category", "Invalid category"));

        ConstraintViolationException exception = new ConstraintViolationException(violations);

        ValidationErrorResponse response = controllerAdvice.handleConstraintViolationException(exception);

        assertThat(response).isNotNull();
        assertEquals("Validation failed", response.message());
        assertThat(response.errors()).hasSize(2);
    }

    private ConstraintViolation<?> createMockViolation(String propertyPath, String message) {
        return new ConstraintViolation<Object>() {
            @Override
            public String getMessage() {
                return message;
            }

            @Override
            public String getMessageTemplate() {
                return message;
            }

            @Override
            public Object getRootBean() {
                return null;
            }

            @Override
            public Class<Object> getRootBeanClass() {
                return Object.class;
            }

            @Override
            public Object getLeafBean() {
                return null;
            }

            @Override
            public Object[] getExecutableParameters() {
                return new Object[0];
            }

            @Override
            public Object getExecutableReturnValue() {
                return null;
            }

            @Override
            public Path getPropertyPath() {
                return new Path() {
                    @Override
                    public java.util.Iterator<Node> iterator() {
                        return java.util.Collections.emptyIterator();
                    }

                    @Override
                    public String toString() {
                        return propertyPath;
                    }
                };
            }

            @Override
            public Object getInvalidValue() {
                return null;
            }

            @Override
            public ConstraintDescriptor<?> getConstraintDescriptor() {
                return null;
            }

            @Override
            public <U> U unwrap(Class<U> type) {
                return null;
            }
        };
    }
}
