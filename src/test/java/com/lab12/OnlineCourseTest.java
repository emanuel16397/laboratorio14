package com.lab12;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import com.lab12.models.OnlineCourse;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

@TestMethodOrder(OrderAnnotation.class)
class OnlineCourseTest {

    private OnlineCourse onlineCourse;

    @BeforeEach
    void setUp() {
        onlineCourse = new OnlineCourse("Testing Online", 8, "Profesor Y", "Udemy");
    }

    @AfterEach
    void tearDown() {
        onlineCourse = null;
    }

    // ----------------------- MethodSource ------------------------
    static Stream<String> providePlatforms() {
        return Stream.of("Udemy", "Platzi", "Coursera");
    }

    @Order(1)
    @Tag("regression")
    @ParameterizedTest
    @MethodSource("providePlatforms")
    @DisplayName("Cambiar plataforma usando MethodSource")
    void testPlatformsMethodSource(String platform) {
        onlineCourse.setPlatform(platform);
        assertEquals(platform, onlineCourse.getPlatform());
    }

    // ---------------- Null y Empty ---------------------
    @Order(2)
    @Tag("smoke")
    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Plataforma no debe aceptar nulos o vacíos")
    void testNullOrEmptyPlatform(String platform) {
        onlineCourse.setPlatform(platform);
        assertEquals(platform, onlineCourse.getPlatform()); 
    }

    @Order(3)
    @Test
    @DisplayName("Duración mínima válida en curso online")
    void testNegativeDuration() {
        onlineCourse.setDuration(-3);
        assertEquals(0, onlineCourse.getDuration());
    }
}
