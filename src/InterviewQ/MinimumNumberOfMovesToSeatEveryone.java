package InterviewQ;

import java.util.Arrays;

public class MinimumNumberOfMovesToSeatEveryone {
    public static void main(String[] args) {

    }

    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int minMoves = 0;
        for(int i=0; i<seats.length; i++){
            minMoves += Math.abs(seats[i] - students[i]);
        }
        return minMoves;
    }
}
