package ru.mirea.kulikov.pr2.computer;

import java.util.Objects;

public record Computer(Brand brand, String model, Processor processor, Memory memory, Monitor monitor) {
    public Computer {
        Objects.requireNonNull(brand);
        Objects.requireNonNull(processor);
        Objects.requireNonNull(memory);
        Objects.requireNonNull(monitor);
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Введите модель компьютера.");
        }
    }

    @Override
    public String toString() {
        return "%s %s, %s (%d ядер), %d ГБ, экран %.1f″ %s".formatted(
                brand, model, processor.model(), processor.cores(), memory.gigabytes(),
                monitor.diagonal(), monitor.resolution());
    }
}
