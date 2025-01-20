//given an arr and int k return arr containing the no of uniques in each subarr of size k
import java.util.*;

public class main {
    
    public static void main (String[] args) {
        int[] A = {3,2,1,3,5,6,2,5,5,7};
        int k=4;
        System.out.println(Arrays.toString(solve(A, k)));
    }

    static int[] solve (int[] A, int k) {

        int[] result = new int[A.length-k+1];
        for (int i=0; i<=A.length-k; i++) {
            HashSet<Integer> map = new HashSet<>();
            for (int j=i; j<i+k; j++) {
                map.add(A[j]);
            }
            result[i] = map.size();
        }

        return result;

    }

}
