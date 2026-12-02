package ru.mirea.kulikov.pr2.builder;

import java.util.ArrayList;
import java.util.List;

public class ObservableStringBuilder extends DelegatingStringBuilder<ObservableStringBuilder> {
    private final List<ChangeListener> listeners = new ArrayList<>();

    @FunctionalInterface
    public interface ChangeListener {
        void onChange(String previous, String current);
    }

    public ObservableStringBuilder() {
        super(new StringBuilder());
    }

    public ObservableStringBuilder(int capacity) {
        super(new StringBuilder(capacity));
    }

    public ObservableStringBuilder(String value) {
        super(new StringBuilder(value));
    }

    public ObservableStringBuilder(CharSequence value) {
        super(new StringBuilder(value));
    }

    @Override
    protected ObservableStringBuilder self() {
        return this;
    }

    @Override
    protected void textChanged(String previous) {
        String current = toString();
        for (ChangeListener listener : List.copyOf(listeners)) {
            listener.onChange(previous, current);
        }
    }

    public void addListener(ChangeListener listener) {
        listeners.add(java.util.Objects.requireNonNull(listener));
    }

    public void removeListener(ChangeListener listener) {
        listeners.remove(listener);
    }
}
