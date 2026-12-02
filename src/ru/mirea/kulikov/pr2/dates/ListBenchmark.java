package ru.mirea.kulikov.pr2.dates;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;

public class ListBenchmark {
    private static final int SIZE = 20_000;
    private static final int OPERATIONS = 1_000;
    private static final int WARMUP = 4;
    private static final int TRIALS = 7;
    private static volatile long result;

    public static void main(String[] args) {
        System.out.printf("Размер списка: %d. Операций за прогон: %d.%n", SIZE, OPERATIONS);
        System.out.printf("%-23s %16s %16s%n", "Операция", "ArrayList, мкс", "LinkedList, мкс");
        compare("Вставка в середину", (list, i) -> {
            list.add(list.size() / 2, i);
            return list.size();
        });
        compare("Удаление из середины", (list, i) -> list.remove(list.size() / 2));
        compare("Добавление в конец", (list, i) -> {
            list.add(i);
            return list.size();
        });
        compare("Поиск по значению", (list, i) -> list.indexOf(SIZE - 1 - i));
    }

    private static void compare(String name, Operation operation) {
        long[] array = new long[TRIALS];
        long[] linked = new long[TRIALS];
        for (int i = 0; i < WARMUP + TRIALS; i++) {
            long arrayTime;
            long linkedTime;
            if (i % 2 == 0) {
                arrayTime = measure(() -> new ArrayList<>(SIZE + OPERATIONS), operation);
                linkedTime = measure(LinkedList::new, operation);
            } else {
                linkedTime = measure(LinkedList::new, operation);
                arrayTime = measure(() -> new ArrayList<>(SIZE + OPERATIONS), operation);
            }
            if (i >= WARMUP) {
                array[i - WARMUP] = arrayTime;
                linked[i - WARMUP] = linkedTime;
            }
        }
        Arrays.sort(array);
        Arrays.sort(linked);
        System.out.printf("%-23s %16.1f %16.1f%n", name,
                array[TRIALS / 2] / 1000.0, linked[TRIALS / 2] / 1000.0);
    }

    private static long measure(Supplier<List<Integer>> factory, Operation operation) {
        List<Integer> list = factory.get();
        for (int i = 0; i < SIZE; i++) {
            list.add(i);
        }
        long checksum = 0;
        long start = System.nanoTime();
        for (int i = 0; i < OPERATIONS; i++) {
            checksum += operation.apply(list, i);
        }
        long elapsed = System.nanoTime() - start;
        result = checksum;
        return elapsed;
    }

    @FunctionalInterface
    private interface Operation {
        int apply(List<Integer> list, int index);
    }
}
