//given an arr check if a subarr exist whose sum is divisible by given int k
import java.util.*;

public class main {
    
    public static void main (String[] args) {

        int[] A = {};
        int k = 0;
        System.out.println(solve(A, k));

    }

    static boolean solve (int[] A, int k) {

        boolean result = false;

        int[] sum_arr = make_sum_arr(A);
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i=0; i<A.length; i++) {
            
        }

        return result;

    }

    static int[] make_sum_arr(int[] A) {

        int[] result = new int[A.length];
        for (int i=0; i<A.length; i++) {
            if (i==0) result[i] = A[i];
            else result[i] = A[i] + result[i-1];
        }
        return result;

    }

}
