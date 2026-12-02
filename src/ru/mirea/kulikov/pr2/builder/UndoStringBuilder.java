package ru.mirea.kulikov.pr2.builder;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoStringBuilder extends DelegatingStringBuilder<UndoStringBuilder> {
    private final Deque<Runnable> history = new ArrayDeque<>();

    public UndoStringBuilder() {
        super(new StringBuilder());
    }

    public UndoStringBuilder(int capacity) {
        super(new StringBuilder(capacity));
    }

    public UndoStringBuilder(String value) {
        super(new StringBuilder(value));
    }

    public UndoStringBuilder(CharSequence value) {
        super(new StringBuilder(value));
    }

    @Override
    protected UndoStringBuilder self() {
        return this;
    }

    @Override
    protected void textChanged(String previous) {
        history.push(() -> restoreText(previous));
    }

    public boolean undo() {
        Runnable command = history.poll();
        if (command == null) {
            return false;
        }
        command.run();
        return true;
    }
}
