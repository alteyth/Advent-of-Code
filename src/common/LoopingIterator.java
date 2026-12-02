package common;

import java.util.Iterator;
import java.util.List;

public class LoopingIterator<T> implements Iterator<T> {
    private int index;
    private final List<T> elements;

    public LoopingIterator(List<T> elements) {
        if (elements.isEmpty()) {
            throw new IllegalArgumentException("List cannot be empty");
        }
        this.elements = elements;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return true;
    }

    @Override
    public T next() {
        if (this.index > this.elements.size() - 1) {
            this.index = 0;
        }
        return this.elements.get(this.index++);
    }
}
