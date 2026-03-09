package com.example;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class KalkulatorTest {
    @Test
    void testBagi() {
        Kalkulator kalkulator = new Kalkulator(10, 5);
        int hasil = kalkulator.bagi();
        int expected = 2;
        assertEquals(expected, hasil);
    }

    @Test
    void testKali() {
        Kalkulator kalkulator = new Kalkulator(8, 2);
        int hasil = kalkulator.kali();
        int expected = 16;
        assertAll(
            () -> assertEquals(8, kalkulator.a),
            () -> assertEquals(2, kalkulator.b),
            () -> assertEquals(expected, hasil)
        );
    }

    @Test
    void testKurang() {
        Kalkulator kalkulator = new Kalkulator(8, 2);
        int hasil = kalkulator.kurang();
        int expected = 6;
        assertEquals(expected, hasil);
    }

    @Test
    void testTambah() {
        Kalkulator kalkulator = new Kalkulator(8, 2);
        int hasil = kalkulator.tambah();
        int expected = 10;
        assertEquals(expected, hasil);
    }

    @ParameterizedTest(name ="Eksekusi ke-{index}, nilai: {arguments}")
    @ValueSource(ints = {2, 4, 6})   
    void testIsEven(int number) {
        Kalkulator kalkulator = new Kalkulator(0,0);
        assertTrue(kalkulator.isEven(number));
    }

    @ParameterizedTest
    @CsvSource({
        "8, 2, 10",
        "5, 3, 8",
        "0, 0, 0",
        "-1, -1, -2"
    })
    void tambahParameterized(int a, int b, int expected) {
        Kalkulator kalkulator = new Kalkulator(a, b);
        int hasil = kalkulator.tambah();
        assertEquals(expected, hasil);
    }

    private static Stream<Arguments> provideParameters() {
        return Stream.of(
            Arguments.of(2, 4, 6),
            Arguments.of(1, 2, 3),
            Arguments.of(100, 500, 600)
        );
    }

    @ParameterizedTest
    @MethodSource("provideParameters")
    void tambahParam(int a, int b, int expected) {
        Kalkulator kalkulator = new Kalkulator(a, b);
        int result = kalkulator.tambah();
        assertEquals(expected, result);
    }
}
