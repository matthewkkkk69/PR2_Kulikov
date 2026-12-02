package ru.mirea.kulikov.pr2.strings;

public class ProcessStrings implements StringOperations {
    @Override
    public int countCharacters(String value) {
        return value.codePointCount(0, value.length());
    }

    @Override
    public String oddCharacters(String value) {
        StringBuilder result = new StringBuilder();
        int position = 1;
        for (int offset = 0; offset < value.length(); position++) {
            int character = value.codePointAt(offset);
            if (position % 2 == 1) {
                result.appendCodePoint(character);
            }
            offset += Character.charCount(character);
        }
        return result.toString();
    }

    @Override
    public String reverse(String value) {
        return new StringBuilder(value).reverse().toString();
    }
}
