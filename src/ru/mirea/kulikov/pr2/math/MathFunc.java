package ru.mirea.kulikov.pr2.math;

public class MathFunc implements MathCalculable {
    @Override
    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double complexModulus(double real, double imaginary) {
        return Math.hypot(real, imaginary);
    }

    public double circumference(double radius) {
        return 2 * PI * radius;
    }
}
