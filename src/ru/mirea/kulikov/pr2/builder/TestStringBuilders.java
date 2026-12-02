package ru.mirea.kulikov.pr2.builder;

public class TestStringBuilders {
    public static void main(String[] args) {
        UndoStringBuilder undo = new UndoStringBuilder("Java");
        undo.append("!").insert(0, "Привет, ");
        System.out.println("После двух операций: " + undo);
        undo.undo();
        System.out.println("Отмена вставки: " + undo);
        undo.undo();
        System.out.println("Отмена добавления: " + undo);
        System.out.println("Пустая история: undo() = " + undo.undo());

        ObservableStringBuilder observable = new ObservableStringBuilder("Java");
        ObservableStringBuilder.ChangeListener listener = (previous, current) ->
                System.out.printf("Изменение «%s» → «%s»%n", previous, current);
        observable.addListener(listener);
        observable.append("!");
        observable.replace(0, 4, "ООП");
        observable.removeListener(listener);
        observable.reverse();
        System.out.println("После отписки: " + observable);
    }
}
