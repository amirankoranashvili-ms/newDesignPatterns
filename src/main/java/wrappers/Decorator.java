package wrappers;

public class Decorator {

    public static void main(String[] args) {
        Beverage base = new Espresso();
        Beverage doubleMochaCreamEspresso = new Mocha(new Mocha(new Cream(base)));
    }

    interface Beverage {
        double price();
    }

    static class Espresso implements Beverage {
        @Override
        public double price() {
            return 2.0;
        }
    }

    static class Cream implements Beverage {
        static double ADDITIONAL_COST = 0.5;
        Beverage core;

        public Cream(Beverage core) {
            this.core = core;
        }

        @Override
        public double price() {
            return core.price() + ADDITIONAL_COST;
        }
    }

    static class Mocha implements Beverage {
        static double ADDITIONAL_COST = 0.8;
        Beverage core;

        public Mocha(Beverage core) {
            this.core = core;
        }

        @Override
        public double price() {
            return core.price() + ADDITIONAL_COST;
        }
    }

}
