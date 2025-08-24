package InterviewQ;

import java.util.Arrays;

public class QueriesNumberOfPointsInCircle {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(countPoints(
                new int[][]{{1, 3}, {3, 3}, {5, 3}, {2, 2}},
                new int[][]{{2, 3, 1}, {4, 3, 1}, {1, 1, 2}}))
        );
    }
    private static int[] countPoints(int[][] points, int[][] queries) {
        int[] result = new int[queries.length];

        for(int i=0; i<queries.length; i++){
            int x = queries[i][0];
            int y = queries[i][1];
            int r = queries[i][2];

            int numberOfPoints = 0;
            for(int m=0; m<points.length; m++){
                int pointX = points[m][0];
                int pointY = points[m][1];

                double d = Math.sqrt(( Math.pow((pointX-x), 2) + Math.pow((pointY-y), 2) ));
                if(d <= r ) numberOfPoints++;
            }
            result[i] = numberOfPoints;
        }

        return result;
    }
}
