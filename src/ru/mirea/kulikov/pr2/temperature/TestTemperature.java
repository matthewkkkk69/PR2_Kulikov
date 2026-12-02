package ru.mirea.kulikov.pr2.temperature;

public class TestTemperature {
    public static void main(String[] args) {
        Convertable kelvin = celsius -> celsius + 273.15;
        Convertable fahrenheit = celsius -> celsius * 9.0 / 5 + 32;
        for (double celsius : new double[] {0, 25, -40, 100}) {
            System.out.printf("%.2f °C = %.2f K = %.2f °F%n",
                    celsius, kelvin.convert(celsius), fahrenheit.convert(celsius));
        }
    }
}
