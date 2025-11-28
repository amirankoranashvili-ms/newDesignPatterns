package creation;

import java.util.concurrent.atomic.AtomicInteger;

public class Singleton {

    static class CounterSingleton {
        private static final CounterSingleton INSTANCE = new CounterSingleton();
        private final AtomicInteger counter;

        private CounterSingleton() {
            counter = new AtomicInteger(0);
        }

        public static CounterSingleton getInstance() {
           return INSTANCE;
        }

        public int getCounter() {
            return counter.get();
        }

        public void increment() {
            counter.incrementAndGet();
        }
    }

}
