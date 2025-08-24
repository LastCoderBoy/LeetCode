package InterviewQ;

public class CenterOfStarGraph {
    public static void main(String[] args) {
        System.out.println(findCenter(new int[][]{
                {1,2},{5,1},{1,3},{1,4}
        }));
    }

    private static int findCenter(int[][] edges) {
        return edges[0][0]==edges[1][0] || edges[0][0]==edges[1][1] ? edges[0][0]: edges[0][1];
    }
}
