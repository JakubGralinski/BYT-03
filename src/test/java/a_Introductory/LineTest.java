package a_Introductory;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for Line
 */
public class LineTest {
    
    @Test
    public void testLineCreation() {
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(3.0, 4.0);
        Line line = new Line(p1, p2);
        
        assertEquals("Start point should be p1", p1, line.getStart());
        assertEquals("End point should be p2", p2, line.getEnd());
    }
    
    @Test
    public void testLineLength() {
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(3.0, 4.0);
        Line line = new Line(p1, p2);
        
        // Length should be sqrt(3^2 + 4^2) = 5
        assertEquals("Line length should be 5.0", 5.0, line.length(), 0.0001);
    }
}

