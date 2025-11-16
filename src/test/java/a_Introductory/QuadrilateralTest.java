package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for Quadrilateral
 */
public class QuadrilateralTest {
    
    @Test
    public void testIsRectangle() {
        // Create a rectangle with corners at (0,0), (4,0), (4,3), (0,3)
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(4.0, 0.0);
        Point p3 = new Point(4.0, 3.0);
        Point p4 = new Point(0.0, 3.0);
        Quadrilateral rect = new Quadrilateral(p1, p2, p3, p4);
        
        assertTrue("Should be a rectangle", rect.isRectangle());
    }
    
    @Test
    public void testIsNotRectangle() {
        // Create a non-rectangle quadrilateral
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(4.0, 0.0);
        Point p3 = new Point(5.0, 3.0);
        Point p4 = new Point(1.0, 3.0);
        Quadrilateral quad = new Quadrilateral(p1, p2, p3, p4);
        
        assertFalse("Should not be a rectangle", quad.isRectangle());
    }
    
    @Test
    public void testIsSquare() {
        // Create a square with corners at (0,0), (2,0), (2,2), (0,2)
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(2.0, 0.0);
        Point p3 = new Point(2.0, 2.0);
        Point p4 = new Point(0.0, 2.0);
        Quadrilateral square = new Quadrilateral(p1, p2, p3, p4);
        
        assertTrue("Should be a square", square.isSquare());
    }
    
    @Test
    public void testIsNotSquare() {
        // Create a rectangle that is not a square
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(4.0, 0.0);
        Point p3 = new Point(4.0, 3.0);
        Point p4 = new Point(0.0, 3.0);
        Quadrilateral rect = new Quadrilateral(p1, p2, p3, p4);
        
        assertFalse("Rectangle with different side lengths should not be a square", rect.isSquare());
    }
}

