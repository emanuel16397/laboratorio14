package com.lab12;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import com.lab12.models.Course;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(OrderAnnotation.class)
class CourseTest {

    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("Java", 10, "Profesor X");
    }

    @AfterEach
    void tearDown() {
        course = null;
    }

    // ----------------------------------------------
    // PARTE 1 → MethodSource
    // ----------------------------------------------
    static Stream<Arguments> provideCourseData() {
        return Stream.of(
                Arguments.of("Python", 15),
                Arguments.of("DevOps", 20),
                Arguments.of("Testing", 12)
        );
    }

    @Order(1)
    @Tag("regression")
    @DisplayName("Actualizar título y duración con MethodSource")
    @ParameterizedTest
    @MethodSource("provideCourseData")
    void testUpdateInfoWithMethodSource(String title, int duration) {
        course.setTitle(title);
        course.setDuration(duration);

        assertEquals(title, course.getTitle());
        assertEquals(duration, course.getDuration());
    }

    // ----------------------------------------------
    // PARTE 2 → Null y Empty Source
    // ----------------------------------------------
    @Order(2)
    @Tag("smoke")
    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Profesor nulo o vacío debe ser Unassigned")
    void testNullOrEmptyProfessor(String invalidProfessor) {
        course.setProfessor(invalidProfessor);

        assertEquals("Unassigned", course.getProfessor());
    }

    // ----------------------------------------------
    // ORDEN → tercer test
    // ----------------------------------------------
    @Order(3)
    @Tag("regression")
    @Test
    @DisplayName("Validar duración mínima")
    void testNegativeDuration() {
        course.setDuration(-10);
        assertEquals(0, course.getDuration());
    }
}

    