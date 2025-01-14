import java.util.*;

public class correct {
    public static void main (String[] args) {

        int[] A = {3, 1, 5, 2, 7, 9, 4};
        int B = 12;
        System.out.println(solve(A, B));

    }

    static boolean solve (int[] A, int B) {

        boolean result = false;

        HashSet<Integer> a = new HashSet<>();

        for (int i=0; i<A.length; i++) {

            int tmp = B-A[i];
            if (a.contains(tmp)) {
                result = true;
                break;
            } else {
                a.add(A[i]);
            }

        }

        return result;

    }

}
