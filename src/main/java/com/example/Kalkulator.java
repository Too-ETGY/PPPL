package com.example;
// import org.junit.jupiter.api.Test;

public class Kalkulator {
    public int a, b;
    
    public Kalkulator(int a, int b) {
        this.a = a;
        this.b = b;
    }  

    public int tambah() {
        return a + b;
    }
    public int kurang() {
        return a - b;
    }

    public int kali() {
        return a * b;
    }

    public int bagi() {
        if (b != 0) {
            return a / b;
        } else {
            throw new ArithmeticException("Pembagian dengan nol tidak diperbolehkan");
        }
    }

    public boolean isEven(int number) {
        return number % 2 == 0;
    }
}