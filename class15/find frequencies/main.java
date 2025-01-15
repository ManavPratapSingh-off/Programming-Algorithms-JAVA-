//given an array and some queries, find the frequency of occurence of queries in the arr
import java.util.*;

public class main {
    public static void main (String[] args) {
        int[] A = {3,5,2,3,6,5,5,2,5};
        int[] q = {3,5,2,6};

        System.out.println(Arrays.toString(solve(A, q)));

    }

    public static int[] solve (int[] A, int[] Q) {

        int[] result = new int[Q.length];

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0; i<A.length; i++) {

            if (map.containsKey(A[i])) {
                int val = map.get(A[i]);
                map.put(A[i], val+1);
            } else {
                map.put(A[i], 1);
            }

        }

        for (int i=0; i<Q.length; i++) {
            if (map.containsKey(Q[i])) {
                result[i] = map.get(Q[i]);
            }
        }

        return result;

    }

}
