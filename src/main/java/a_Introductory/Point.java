package a_Introductory;

public class Point {
    public double x;
    public double y;
    
    // Creates a new point at the specified coordinates
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    // Creates a vector from this point to another point
    public Vector2D vectorTo(Point other) {
        return new Vector2D(other.x - this.x, other.y - this.y);
    }
}

