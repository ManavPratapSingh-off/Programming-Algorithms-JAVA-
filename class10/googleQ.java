package DSA.class10;

import java.util.Arrays;

public class googleQ {
    public static void main (String[] args) {

        int N = 7;
        int[][] Q = {
            {2, 4, 1},
            {3, 5, 2},
            {1, 4, 4}
        };

        int[] result = new int[N];

        for (int i=0; i<Q.length; i++) {
            int e, s = Q[i][0];
            e = Q[i][1];
            int val = Q[i][2];
            for (int j=s; j<=e; j++) {
                result[j] += val;
            }
            
        }

        System.out.println(Arrays.toString(result));

    }
    
}
