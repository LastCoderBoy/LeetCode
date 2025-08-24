package InterviewQ;

import java.util.Arrays;

public class WidestVerticalBetweenTwoPoints {
    public static void main(String[] args) {
        System.out.println(maxWidthOfVerticalArea(new int[][]{
                {8,7},{9,9},
                {7,4},{9,7}
        }));
    }

    private static int maxWidthOfVerticalArea(int[][] points) {
        Arrays.sort(points, (x, y) -> Integer.compare(x[0],y[0]));

        int maxWidth = 0;
        int diff = 0;
        for(int i=1; i<points.length; i++){
            int x = points[i][0];
            int previousX = points[i-1][0];
            diff = Math.abs(x-previousX);
            maxWidth = Math.max(diff, maxWidth);
        }
        return maxWidth;
    }
}
