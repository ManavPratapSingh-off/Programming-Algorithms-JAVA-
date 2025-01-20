//given an arr and int k check if there exist a subarr with sum k
import java.util.*;

public class main {
    
    public static void main (String[] args) {
        int[] A = {3,2,1,-2,-3,5,7,2,10};
        int k = 12;
        System.out.println(solve(A, k));
    }

    static boolean solve (int[] A, int k) {

        boolean result = false;

        int[] sum_arr = make_sum_arr(A);
        HashSet<Integer> map = new HashSet<>();
        for (int num : sum_arr) {
            if (map.contains(num-k)) {
                result = true;
                break;
            } else map.add(num);
        }

        return result;

    }

    static int[] make_sum_arr (int[] A) {

        int[] result = new int[A.length];
        for (int i=0; i<A.length; i++) {
            if (i==0) result[i]=A[i];
            else result[i] = A[i]+result[i-1];
        }
        return result;

    }

}
