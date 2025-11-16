package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for Point
 */
public class PointTest {
    
    @Test
    public void testPointCreation() {
        Point p = new Point(3.0, 4.0);
        assertEquals("X coordinate should be 3.0", 3.0, p.x, 0.0001);
        assertEquals("Y coordinate should be 4.0", 4.0, p.y, 0.0001);
    }
    
    @Test
    public void testVectorTo() {
        Point p1 = new Point(1.0, 2.0);
        Point p2 = new Point(4.0, 6.0);
        Vector2D v = p1.vectorTo(p2);
        assertEquals("Vector X component should be 3.0", 3.0, v.x, 0.0001);
        assertEquals("Vector Y component should be 4.0", 4.0, v.y, 0.0001);
    }
}

