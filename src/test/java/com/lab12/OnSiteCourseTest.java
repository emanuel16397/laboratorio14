package com.lab12;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import com.lab12.models.OnSiteCourse;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(OrderAnnotation.class)
class OnSiteCourseTest {

    private OnSiteCourse onSiteCourse;

    @BeforeEach
    void setUp() {
        onSiteCourse = new OnSiteCourse("Testing", 12, "Profesor Z", "Lab 1", 20);
    }

    @AfterEach
    void tearDown() {
        onSiteCourse = null;
    }

    // -------------------- MethodSource ---------------------
    static Stream<Arguments> provideQuotaData() {
        return Stream.of(
                Arguments.of(10),
                Arguments.of(30),
                Arguments.of(-5)  // debería volverse 0
        );
    }

    @Order(1)
    @Tag("regression")
    @ParameterizedTest
    @MethodSource("provideQuotaData")
    @DisplayName("Actualizar cupo máximo con MethodSource")
    void testQuota(int quota) {
        onSiteCourse.setMaxQuota(quota);

        if (quota < 0) {
            assertEquals(0, onSiteCourse.getMaxQuota());
        } else {
            assertEquals(quota, onSiteCourse.getMaxQuota());
        }
    }

    // -------------------- Null / Empty ---------------------
    @Order(2)
    @Tag("smoke")
    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Sala nula o vacía debe asignarse directamente")
    void testNullOrEmptyRoom(String room) {
        onSiteCourse.setRoom(room);
        assertEquals(room, onSiteCourse.getRoom());
    }

    @Order(3)
    @Test
    @DisplayName("Duración mínima válida curso presencial")
    void testNegativeDuration() {
        onSiteCourse.setDuration(-10);
        assertEquals(0, onSiteCourse.getDuration());
    }
}
