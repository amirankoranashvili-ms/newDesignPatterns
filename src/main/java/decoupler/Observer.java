package decoupler;

import java.util.HashSet;
import java.util.Set;

public class Observer {

    static class Publisher {
        private final Set<Subscriber> subscribers = new HashSet<>();

        public boolean addSubscriber(Subscriber newSub) {
            return subscribers.add(newSub);
        }

        public boolean removeSubscriber(Subscriber oldSub) {
            return subscribers.remove(oldSub);
        }

        public void publish(String newData) {
            subscribers.forEach(sub -> sub.update(newData));
        }
    }


    static class Subscriber {
        private Publisher publisher;
        private String data;

        public Subscriber(Publisher publisher) {
            this.publisher = publisher;
        }

        public void update(String newData) {
            this.data = newData;
        }

        public Publisher getPublisher() {
            return publisher;
        }

        public String getData() {
            return data;
        }
    }

}
