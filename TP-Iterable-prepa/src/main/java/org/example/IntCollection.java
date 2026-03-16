package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IntCollection implements Iterable<Integer> {
    private final int[] elements;
    private final int size;

    public IntCollection(int[] elements) {
        this.elements = elements;
        this.size = elements.length;
    }

    @Override
    public Iterator<Integer> iterator() {
        return ascendingIterator();  // default iterator
    }

    // Itérateur pour un parcours croissant
    public Iterator<Integer> ascendingIterator() {
        return new AscendingIterator();
    }

    // Itérateur pour un parcours décroissant
    public Iterator<Integer> descendingIterator() {
        return new DescendingIterator();
    }

    // Itérateur avec filtrage (ex : valeurs paires)
    public Iterator<Integer> evenIterator() {
        return new EvenIterator();
    }

    // Inner class pour parcours croissant
    private class AscendingIterator implements Iterator<Integer> {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < size;
        }

        @Override
        public Integer next() {
            if (!hasNext())
                throw new NoSuchElementException();
            return elements[index++];
        }
    }

    // Inner class pour parcours décroissant
    private class DescendingIterator implements Iterator<Integer> {
        private int index = size - 1;

        @Override
        public boolean hasNext() {
            return index >= 0;
        }

        @Override
        public Integer next() {
            if (!hasNext())
                throw new NoSuchElementException();
            return elements[index--];
        }
    }

    // Inner class pour filtrer les valeurs paires uniquement
    private class EvenIterator implements Iterator<Integer> {
        private int index = 0;

        private void moveToNextEven() {
            while (index < size && elements[index] % 2 != 0) {
                index++;
            }
        }

        @Override
        public boolean hasNext() {
            moveToNextEven();
            return index < size;
        }

        @Override
        public Integer next() {
            if (!hasNext())
                throw new NoSuchElementException();
            return elements[index++];
        }
    }
}
