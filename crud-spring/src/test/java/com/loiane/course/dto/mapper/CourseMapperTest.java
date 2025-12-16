package com.loiane.course.dto.mapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.loiane.course.Course;
import com.loiane.course.Lesson;
import com.loiane.course.dto.CourseDTO;
import com.loiane.course.dto.CourseRequestDTO;
import com.loiane.course.dto.LessonDTO;
import com.loiane.course.enums.Category;
import com.loiane.course.enums.Status;

class CourseMapperTest {

    private CourseMapper courseMapper;

    @BeforeEach
    void setUp() {
        courseMapper = new CourseMapper();
    }

    @Test
    @DisplayName("Should convert CourseRequestDTO to Course model")
    void testToModel() {
        List<LessonDTO> lessons = List.of(new LessonDTO(0, "Lesson 1", "abcdefgh123"));
        CourseRequestDTO requestDTO = new CourseRequestDTO("Spring Boot", "Back-end", lessons);

        Course course = courseMapper.toModel(requestDTO);

        assertThat(course).isNotNull();
        assertEquals("Spring Boot", course.getName());
        assertEquals(Category.BACK_END, course.getCategory());
        assertThat(course.getLessons()).hasSize(1);
    }

    @Test
    @DisplayName("Should convert CourseRequestDTO with existing lesson ID to Course model")
    void testToModelWithExistingLessonId() {
        List<LessonDTO> lessons = List.of(new LessonDTO(5, "Lesson 1", "abcdefgh123"));
        CourseRequestDTO requestDTO = new CourseRequestDTO("Angular", "Front-end", lessons);

        Course course = courseMapper.toModel(requestDTO);

        assertThat(course).isNotNull();
        assertEquals("Angular", course.getName());
        assertEquals(Category.FRONT_END, course.getCategory());
        assertThat(course.getLessons()).hasSize(1);
        assertThat(course.getLessons().iterator().next().getId()).isEqualTo(5);
    }

    @Test
    @DisplayName("Should convert Course entity to CourseDTO")
    void testToDTO() {
        Course course = createValidCourse();

        CourseDTO dto = courseMapper.toDTO(course);

        assertThat(dto).isNotNull();
        assertEquals(1L, dto.id());
        assertEquals("Spring", dto.name());
        assertEquals("Back-end", dto.category());
        assertThat(dto.lessons()).hasSize(1);
    }

    @Test
    @DisplayName("Should return null when converting null Course to DTO")
    void testToDTOWithNull() {
        CourseDTO dto = courseMapper.toDTO(null);
        assertNull(dto);
    }

    @Test
    @DisplayName("Should convert category value Front-end to FRONT_END enum")
    void testConvertCategoryValueFrontEnd() {
        Category category = courseMapper.convertCategoryValue("Front-end");
        assertEquals(Category.FRONT_END, category);
    }

    @Test
    @DisplayName("Should convert category value Back-end to BACK_END enum")
    void testConvertCategoryValueBackEnd() {
        Category category = courseMapper.convertCategoryValue("Back-end");
        assertEquals(Category.BACK_END, category);
    }

    @Test
    @DisplayName("Should return null when converting null category value")
    void testConvertCategoryValueNull() {
        Category category = courseMapper.convertCategoryValue(null);
        assertNull(category);
    }

    @Test
    @DisplayName("Should throw exception for invalid category value")
    void testConvertCategoryValueInvalid() {
        assertThrows(IllegalArgumentException.class, () -> courseMapper.convertCategoryValue("Invalid"));
    }

    @Test
    @DisplayName("Should convert LessonDTO to Lesson entity")
    void testConvertLessonDTOToLesson() {
        LessonDTO lessonDTO = new LessonDTO(1, "Lesson Name", "youtubeUrl12");

        Lesson lesson = courseMapper.convertLessonDTOToLesson(lessonDTO);

        assertThat(lesson).isNotNull();
        assertEquals(1, lesson.getId());
        assertEquals("Lesson Name", lesson.getName());
        assertEquals("youtubeUrl12", lesson.getYoutubeUrl());
    }

    private Course createValidCourse() {
        Course course = new Course();
        course.setId(1L);
        course.setName("Spring");
        course.setCategory(Category.BACK_END);
        course.setStatus(Status.ACTIVE);

        Lesson lesson = new Lesson();
        lesson.setId(1L);
        lesson.setName("Spring Intro");
        lesson.setYoutubeUrl("abcdefgh123");
        lesson.setCourse(course);
        course.setLessons(Set.of(lesson));

        return course;
    }
}
