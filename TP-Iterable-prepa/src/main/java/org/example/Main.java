package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        // Create an instance of IntCollection
        var intCollection = new IntCollection(new int[]{1, 2, 3, 4, 5});

        // Using the custom iterators with a while
        var ascendingIterator = intCollection.ascendingIterator();
        while(ascendingIterator.hasNext()) {
            int i = ascendingIterator.next();
            System.out.println(i);
        }

        // Using the custom iterators with forEachRemaining
        intCollection
                .descendingIterator()
                .forEachRemaining(System.out::println);

        var evenIterator = intCollection.evenIterator();
        while(evenIterator.hasNext()) {
            int i = evenIterator.next();
            System.out.println(i);
        }

        // Using the Iterable interface directly
        for(int i : intCollection) {
            System.out.println(i);
        }
    }
}



