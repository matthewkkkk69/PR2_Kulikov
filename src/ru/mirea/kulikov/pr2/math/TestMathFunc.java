package ru.mirea.kulikov.pr2.math;

public class TestMathFunc {
    public static void main(String[] args) {
        MathFunc function = new MathFunc();
        MathCalculable calculator = function;
        System.out.printf("2 в степени 10: %.0f%n", calculator.power(2, 10));
        System.out.printf("Модуль числа 3 + 4i: %.0f%n", calculator.complexModulus(3, 4));
        System.out.printf("Длина окружности радиуса 5: %.4f%n", function.circumference(5));
    }
}
