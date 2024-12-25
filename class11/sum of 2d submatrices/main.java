import java.util.*;

public class main {
    
    public static void main (String[] args) {
        int[][] inp = {
            {1, 1},
            {1, 1}
        };
        int I = inp.length;
        int J = inp[0].length;

        ArrayList<Integer> result = new ArrayList<>();

        // for (int i=0; i<I; i++) {
        //     int sum = 0;
        //     for (int j=0; j<J; j++) {
        //         sum += inp[i][j];
        //         result.add(sum);
        //     }
        // }

        // for (int j=0; j<J; j++) {
        //     int sum=0;
        //     for (int i=0; i<I; i++) {
        //         if (i==j && i==0) {
        //             sum+= inp[i][j];
                    
        //         }
        //         else {
        //             sum+=inp[i][j];
        //             result.add(sum);
        //         }
        //     }
        // }

        int[][] psMatrix = new int[I][J];

        for (int i=0; i<I; i++) {
            int sum = 0;
            for (int j=0; j<J; j++) {
                sum += inp[i][j];
                psMatrix[i][j] = sum;
            }
        }

        for (int j=0; j<J; j++) {
            
            for (int i=1; i<I; i++) {
                psMatrix[i][j] += psMatrix[i-1][j];
            }
        }

        for (int i=0; i<I; i++) {
            System.out.println(Arrays.toString(psMatrix[i]));
        }

        int sum=0;
        for (int i=0; i<I; i++) {
            for (int j=0; j<J; j++) {
                sum+=psMatrix[i][j];
            }
        }

        System.out.println(sum);

        
    }

}
