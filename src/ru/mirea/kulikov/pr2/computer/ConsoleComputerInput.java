package ru.mirea.kulikov.pr2.computer;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class ConsoleComputerInput implements ComputerInput {
    private final Scanner scanner;

    public ConsoleComputerInput(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public Computer readComputer() {
        Brand brand = Brand.valueOf(read("Марка " + Arrays.toString(Brand.values())).toUpperCase(Locale.ROOT));
        String model = read("Модель");
        Processor processor = new Processor(read("Процессор"), Integer.parseInt(read("Количество ядер")));
        Memory memory = new Memory(Integer.parseInt(read("Память в ГБ")));
        Monitor monitor = new Monitor(Double.parseDouble(read("Диагональ (дюймы)").replace(',', '.')),
                read("Разрешение экрана"));
        return new Computer(brand, model, processor, memory, monitor);
    }

    String read(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().strip();
    }
}
