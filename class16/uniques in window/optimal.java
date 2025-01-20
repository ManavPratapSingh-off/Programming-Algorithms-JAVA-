
import java.util.*;

public class optimal {

    public static void main (String[] args) {
        int[] A = {3,2,1,3,5,6,2,5,5,7};
        int k = 4;
        System.out.println(Arrays.toString(solve(A, k)));
    }

    static int[] solve (int[] A, int k) {

        int N = A.length;
        int[] result = new int[N-k+1];

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0; i<k; i++) {
            if (map.containsKey(A[i])) {
                map.put(A[i], map.get(A[i])+1);
            } else {
                map.put(A[i], 1);
            }
        }

        //eliminate the first element and add the latest element
        for (int i=0; i<N-k+1; i++) {
            
        }

        return result;

    }

}