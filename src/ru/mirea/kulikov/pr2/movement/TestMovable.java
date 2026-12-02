package ru.mirea.kulikov.pr2.movement;

public class TestMovable {
    public static void main(String[] args) {
        MovableRectangle rectangle = new MovableRectangle(0, 0, 6, 4, 2, 1);
        Movable[] figures = {new MovablePoint(2, 3, 2, 1), new MovableCircle(0, 0, 2, 1, 5), rectangle};
        for (Movable figure : figures) {
            System.out.println("До перемещения: " + figure);
            figure.moveRight();
            figure.moveUp();
            System.out.println("Вправо и вверх: " + figure);
            figure.moveLeft();
            figure.moveDown();
            System.out.println("После возврата: " + figure);
        }
        System.out.println("Скорости углов совпадают: " + rectangle.SpeedTest());
        try {
            new MovableRectangle(0, 0, 6, 4, 2, 1, 3, 1);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
