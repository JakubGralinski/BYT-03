package a_Introductory;

public class Quadrilateral {
    private Point p1, p2, p3, p4;
    
    // Creates a new quadrilateral with four corner points
    public Quadrilateral(Point p1, Point p2, Point p3, Point p4) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.p4 = p4;
    }
    
    // Checks if this quadrilateral is a rectangle using dot product
    public boolean isRectangle() {
        // Get the four sides as vectors
        Vector2D v1 = p1.vectorTo(p2);
        Vector2D v2 = p2.vectorTo(p3);
        Vector2D v3 = p3.vectorTo(p4);
        Vector2D v4 = p4.vectorTo(p1);
        
        // Check if consecutive sides are perpendicular (dot product should be 0)
        // FIXED: Changed > to < for first check - all dot products should be close to 0
        double epsilon = 0.0001;
        return Math.abs(v1.dotProduct(v2)) < epsilon &&
               Math.abs(v2.dotProduct(v3)) < epsilon &&
               Math.abs(v3.dotProduct(v4)) < epsilon &&
               Math.abs(v4.dotProduct(v1)) < epsilon;
    }
    
    // Checks if this quadrilateral is a square
    public boolean isSquare() {
        if (!isRectangle()) {
            return false;
        }
        
        // Check if all sides have equal length
        Line side1 = new Line(p1, p2);
        Line side2 = new Line(p2, p3);
        Line side3 = new Line(p3, p4);
        Line side4 = new Line(p4, p1);
        
        double len1 = side1.length();
        double len2 = side2.length();
        double len3 = side3.length();
        double len4 = side4.length();
        
        double epsilon = 0.0001;
        return Math.abs(len1 - len2) < epsilon &&
               Math.abs(len2 - len3) < epsilon &&
               Math.abs(len3 - len4) < epsilon;
    }
}

