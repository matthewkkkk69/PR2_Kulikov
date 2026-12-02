package ru.mirea.kulikov.pr2.builder;

import java.util.stream.IntStream;

/** Общие операции двух обёрток стандартного StringBuilder. */
public abstract class DelegatingStringBuilder<T extends DelegatingStringBuilder<T>>
        implements CharSequence, Appendable {
    private final StringBuilder builder;

    protected DelegatingStringBuilder(StringBuilder builder) {
        this.builder = builder;
    }

    protected abstract T self();

    protected abstract void textChanged(String previous);

    protected final void restoreText(String value) {
        builder.replace(0, builder.length(), value);
    }

    private T change(Runnable operation) {
        String previous = builder.toString();
        operation.run();
        if (!previous.contentEquals(builder)) {
            textChanged(previous);
        }
        return self();
    }

    public T append(Object value) {
        return change(() -> builder.append(value));
    }

    public T append(String value) {
        return change(() -> builder.append(value));
    }

    public T append(StringBuffer value) {
        return change(() -> builder.append(value));
    }

    public T append(CharSequence value) {
        return change(() -> builder.append(value));
    }

    public T append(CharSequence value, int start, int end) {
        return change(() -> builder.append(value, start, end));
    }

    public T append(char[] value) {
        return change(() -> builder.append(value));
    }

    public T append(char[] value, int offset, int count) {
        return change(() -> builder.append(value, offset, count));
    }

    public T append(boolean value) {
        return change(() -> builder.append(value));
    }

    public T append(char value) {
        return change(() -> builder.append(value));
    }

    public T append(int value) {
        return change(() -> builder.append(value));
    }

    public T append(long value) {
        return change(() -> builder.append(value));
    }

    public T append(float value) {
        return change(() -> builder.append(value));
    }

    public T append(double value) {
        return change(() -> builder.append(value));
    }

    public T appendCodePoint(int codePoint) {
        return change(() -> builder.appendCodePoint(codePoint));
    }

    public T delete(int start, int end) {
        return change(() -> builder.delete(start, end));
    }

    public T deleteCharAt(int index) {
        return change(() -> builder.deleteCharAt(index));
    }

    public T replace(int start, int end, String value) {
        return change(() -> builder.replace(start, end, value));
    }

    public T insert(int index, char[] value, int offset, int count) {
        return change(() -> builder.insert(index, value, offset, count));
    }

    public T insert(int index, Object value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, String value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, char[] value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, CharSequence value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, boolean value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, char value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, int value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, long value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, float value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, double value) {
        return change(() -> builder.insert(index, value));
    }

    public T insert(int index, CharSequence value, int start, int end) {
        return change(() -> builder.insert(index, value, start, end));
    }

    public T reverse() {
        return change(() -> builder.reverse());
    }

    public T repeat(int codePoint, int count) {
        return change(() -> builder.repeat(codePoint, count));
    }

    public T repeat(CharSequence value, int count) {
        return change(() -> builder.repeat(value, count));
    }

    public void setCharAt(int index, char value) {
        change(() -> builder.setCharAt(index, value));
    }

    public void setLength(int length) {
        change(() -> builder.setLength(length));
    }

    public int compareTo(StringBuilder other) {
        return builder.compareTo(other);
    }

    public int indexOf(String value) {
        return builder.indexOf(value);
    }

    public int indexOf(String value, int fromIndex) {
        return builder.indexOf(value, fromIndex);
    }

    public int lastIndexOf(String value) {
        return builder.lastIndexOf(value);
    }

    public int lastIndexOf(String value, int fromIndex) {
        return builder.lastIndexOf(value, fromIndex);
    }

    public String substring(int start) {
        return builder.substring(start);
    }

    public String substring(int start, int end) {
        return builder.substring(start, end);
    }

    public CharSequence subSequence(int start, int end) {
        return builder.subSequence(start, end);
    }

    public void getChars(int start, int end, char[] destination, int offset) {
        builder.getChars(start, end, destination, offset);
    }

    public int offsetByCodePoints(int index, int offset) {
        return builder.offsetByCodePoints(index, offset);
    }

    public int codePointCount(int start, int end) {
        return builder.codePointCount(start, end);
    }

    public int codePointBefore(int index) {
        return builder.codePointBefore(index);
    }

    public int codePointAt(int index) {
        return builder.codePointAt(index);
    }

    public char charAt(int index) {
        return builder.charAt(index);
    }

    public int capacity() {
        return builder.capacity();
    }

    public int length() {
        return builder.length();
    }

    public IntStream codePoints() {
        return builder.codePoints();
    }

    public IntStream chars() {
        return builder.chars();
    }

    public String toString() {
        return builder.toString();
    }

    public void ensureCapacity(int capacity) {
        builder.ensureCapacity(capacity);
    }

    public void trimToSize() {
        builder.trimToSize();
    }
}
