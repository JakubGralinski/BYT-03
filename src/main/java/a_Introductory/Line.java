package a_Introductory;

public class Line {
    private Point start;
    private Point end;
    
    // Creates a new line segment between two points
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    
    public Point getStart() {
        return start;
    }
    
    public Point getEnd() {
        return end;
    }
    
    // Calculates the length of the line segment
    public double length() {
        return start.vectorTo(end).length();
    }
}

