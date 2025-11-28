package anti_if_else;

public class Bridge {

    public static void main(String[] args) {
        Shape blueSphere = new Sphere(new Blue());
        blueSphere.shape();
    }

    static abstract class Shape {
        protected Color color;

        public Shape(Color color) {
            this.color = color;
        }

        abstract void shape();
    }

    static class Sphere extends Shape {
        public Sphere(Color color) {
            super(color);
        }

        @Override
        void shape() {
            System.out.println("This is sphere");
            color.color();
        }
    }

    static class Cube extends Shape {
        public Cube(Color color) {
            super(color);
        }

        @Override
        void shape() {
            System.out.println("This is cube");
            color.color();
        }
    }

    static class Pyramid extends Shape {
        public Pyramid(Color color) {
            super(color);
        }

        @Override
        void shape() {
            System.out.println("This is pyramid");
            color.color();
        }
    }

    interface Color {
        void color();
    }

    static class Red implements Color {
        @Override
        public void color() {
            System.out.println("Coloring Red");
        }
    }

    static class Blue implements Color {
        @Override
        public void color() {
            System.out.println("Coloring Blue");
        }
    }

    static class Green implements Color {
        @Override
        public void color() {
            System.out.println("Coloring Green");
        }
    }

}
