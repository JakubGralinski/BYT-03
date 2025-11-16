package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for Vector2D
 */
public class Vector2DTest {
    
    @Test
    public void testVectorCreation() {
        Vector2D v = new Vector2D(3.0, 4.0);
        assertEquals("X component should be 3.0", 3.0, v.x, 0.0001);
        assertEquals("Y component should be 4.0", 4.0, v.y, 0.0001);
    }
    
    @Test
    public void testDotProduct() {
        Vector2D v1 = new Vector2D(3.0, 4.0);
        Vector2D v2 = new Vector2D(2.0, 1.0);
        // Dot product should be 3*2 + 4*1 = 10
        assertEquals("Dot product should be 10.0", 10.0, v1.dotProduct(v2), 0.0001);
    }
    
    @Test
    public void testDotProductPerpendicular() {
        Vector2D v1 = new Vector2D(1.0, 0.0);
        Vector2D v2 = new Vector2D(0.0, 1.0);
        // Perpendicular vectors have dot product of 0
        assertEquals("Dot product of perpendicular vectors should be 0", 0.0, v1.dotProduct(v2), 0.0001);
    }
    
    @Test
    public void testLength() {
        Vector2D v = new Vector2D(3.0, 4.0);
        // Length should be sqrt(3^2 + 4^2) = sqrt(25) = 5
        assertEquals("Length should be 5.0", 5.0, v.length(), 0.0001);
    }
}

