import java.util.Arrays;

public class MatrixQueries {

    public static void main (String[] args) {
        int[][] input = {
            {3, 2, 4, 1, 6},
            {-1, 4, 3, 2, 4},
            {2, 7, 6, 3, 2},
            {1, 2, 7, 8, 1}
        };

        int[][] psMatrix = new int[input.length][input[0].length];

        for (int i=0; i<input.length; i++) {
            
            for (int j=0; j<input[0].length; j++) {
                if (j == 0) {
                    psMatrix[i][j] = input[i][j];
                }    
                else {
                    psMatrix[i][j] += (psMatrix[i][j-1]+ input[i][j]);
                }
            }

        }
        for (int j=0; j<input[0].length; j++) {
            for (int i=1; i<input.length; i++) {
                psMatrix[i][j] += psMatrix[i-1][j];
            }
        }

        // for (int i=0; i<psMatrix.length; i++) {
        //     System.out.println(Arrays.toString(psMatrix[i]));
        // }

        //Prefix sum matrix formation upto this point

        int[][] Q = {
            {1, 1, 3, 3},
            {1, 2, 2, 4},
            {2, 1, 3, 1}
        };

        int[] result = new int[Q.length];

        for (int i=0; i<Q.length; i++) {
            int sI = Q[i][0];
            int sJ = Q[i][1];
            int eI = Q[i][2];
            int eJ = Q[i][3];

            if (sI>0 && sJ>0){
                result[i] = psMatrix[eI][eJ]+psMatrix[sI-1][sJ-1]-psMatrix[sI-1][eJ]-psMatrix[eI][sJ-1];
            // -psMatrix[sI][sJ]-psMatrix[sI][eJ]-psMatrix[eI][sJ];
            }
            else {
                result[i] = psMatrix[eI][eJ];
            }
        }

        System.out.println(Arrays.toString(result));

    }
}
    

