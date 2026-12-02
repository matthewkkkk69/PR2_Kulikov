package ru.mirea.kulikov.pr2.movement;

public class MovableRectangle implements Movable {
    private final MovablePoint topLeft;
    private final MovablePoint bottomRight;

    public MovableRectangle(int x1, int y1, int x2, int y2, int xSpeed, int ySpeed) {
        this(x1, y1, x2, y2, xSpeed, ySpeed, xSpeed, ySpeed);
    }

    public MovableRectangle(int x1, int y1, int x2, int y2,
                            int topXSpeed, int topYSpeed, int bottomXSpeed, int bottomYSpeed) {
        if (x1 > x2 || y1 > y2) {
            throw new IllegalArgumentException("Углы заданы в неверном порядке.");
        }
        topLeft = new MovablePoint(x1, y1, topXSpeed, topYSpeed);
        bottomRight = new MovablePoint(x2, y2, bottomXSpeed, bottomYSpeed);
        if (!SpeedTest()) {
            throw new IllegalArgumentException("Скорости углов прямоугольника должны совпадать.");
        }
    }

    public final boolean SpeedTest() {
        return topLeft.getXSpeed() == bottomRight.getXSpeed()
                && topLeft.getYSpeed() == bottomRight.getYSpeed();
    }

    @Override
    public void moveUp() {
        topLeft.moveUp();
        bottomRight.moveUp();
    }

    @Override
    public void moveDown() {
        topLeft.moveDown();
        bottomRight.moveDown();
    }

    @Override
    public void moveLeft() {
        topLeft.moveLeft();
        bottomRight.moveLeft();
    }

    @Override
    public void moveRight() {
        topLeft.moveRight();
        bottomRight.moveRight();
    }

    @Override
    public String toString() {
        return "Прямоугольник, верхний левый угол " + topLeft + ", нижний правый угол " + bottomRight;
    }
}
