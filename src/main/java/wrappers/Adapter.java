package wrappers;

import java.util.*;

public class Adapter {

    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>();
        vector.add(1);
        vector.add(2);
        vector.add(3);
        vector.add(4);

        EnumerationIterator<Integer> converter = new EnumerationIterator<>(vector.elements());

        while (converter.hasNext()) {
            System.out.println(converter.next());
        }

    }

    public static class EnumerationIterator<T> implements Iterator<T> {

        private final Enumeration<T> enumeration;

        public EnumerationIterator(Enumeration<T> enumeration) {
            this.enumeration = enumeration;
        }

        @Override
        public boolean hasNext() {
            return enumeration.hasMoreElements();
        }

        @Override
        public T next() {
            return enumeration.nextElement();
        }
    }

}
