package a_Introductory;

public class Vector2D {
    public double x;
    public double y;
    
    // Creates a new vector
    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    // Calculates the dot product of this vector with another vector
    public double dotProduct(Vector2D other) {
        // FIXED: Changed subtraction to addition for correct dot product calculation
        return this.x * other.x + this.y * other.y;
    }
    
    // Calculates the length of this vector
    public double length() {
        return Math.sqrt(x * x + y * y);
    }
}

