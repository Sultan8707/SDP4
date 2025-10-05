package bridge;

public class VectorRenderer implements Renderer {

    @Override
    public void renderCircle(float radius) {
        System.out.println("Drawing a vector circle with radius " + radius);
    }

    @Override
    public void renderSquare(float side) {
        System.out.println("Drawing a vector square with side " + side);
    }
}

