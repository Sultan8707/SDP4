package bridge;

public class Main {
    public static void main(String[] args) {
        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        Shape circle = new Circle(vector, 5);
        Shape square = new Square(raster, 3);

        circle.draw();    // Drawing a vector circle with radius 5.0
        square.draw();    // Drawing pixels for a square with side 3.0

        circle.resize(2);
        circle.draw();    // Drawing a vector circle with radius 10.0
    }
}
