package ru.mirea.kulikov.pr2.api;

import java.util.Random;

public class TestRandom {
    public static void main(String[] args) {
        Random random = new Random(1000);
        for (int index = 1; index <= 50; index++) {
            System.out.printf("%3d", random.nextInt(100));
            if (index % 10 == 0) {
                System.out.println();
            }
        }
    }
}
