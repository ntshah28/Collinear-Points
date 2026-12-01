import java.util.ArrayList;
import java.util.Arrays;

/******************************************************************************
 *  BruteCollinearPoints.java                         *** STUDENT FILE ***
 *
 *  Finds every line segment that connects exactly 4 points, by examining
 *  every combination of 4 points (brute force).
 *
 *  REQUIREMENTS
 *  - For each group of 4 collinear points p, q, r, s, check whether the
 *    slopes p->q, p->r, and p->s are all equal.
 *  - Include each line segment containing 4 points exactly once.
 *    If 4 points appear on a segment in the order p -> q -> r -> s, include
 *    either p -> s or s -> p (but not both), and do not include sub-segments
 *    such as p -> r or q -> r.
 *  - You may assume the input has NO 5 or more collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data: if the caller
 *    modifies the returned array, the next call to segments() must still
 *    return the correct segments.
 *
 *  PERFORMANCE
 *  - Time proportional to n^4 in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class BruteCollinearPoints {

    // TODO: add your instance variables here
    private ArrayList<LineSegment> found = new ArrayList<>();


    /**
     * Finds all line segments containing 4 points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    public BruteCollinearPoints(Point[] points) {
        // TODO
        if(points==null) {throw new IllegalArgumentException("null");}
        Point[] p = Arrays.copyOf(points,points.length);
        for(int x = 0 ; x<points.length;x++) {
            if(p[x] == (null)) {
                throw new IllegalArgumentException("null");
            }
        }
        Arrays.sort(p);
        if(p.length<=1) {
            return;
        }

        for (int z = 0; z < p.length; z++) {
            if(z>0 && p[z].slopeTo(p[z-1])==Double.NEGATIVE_INFINITY) {
                throw new IllegalArgumentException("repeat");
            }
        }

        int n = p.length;

        for(int i = 0; i<n;i++) {
            for(int j =i+1; j<n;j++) {
                double sij = p[i].slopeTo(p[j]);
                for(int k =  j+1; k<n; k++) {
                    if(p[i].slopeTo(p[k])!=sij) {
                        continue;
                    }
                    for(int l = k+1; l<n;l++) {
                        if(p[i].slopeTo(p[l])==sij) {
                            found.add(new LineSegment(p[i],p[l]));
                        }
                    }
                }
            }
        }
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        // TODO: replace this line with your code
        return found.size();
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        // TODO: replace this line with your code
        int s = numberOfSegments();
        LineSegment[] ls = new LineSegment[s];
        for(int i = 0 ; i<s;i++ ) {
            ls[i] =found.get(i);
        }
        return ls;
    }
}
