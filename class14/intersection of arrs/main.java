//given two arrays return the intersection of the two
import java.util.*;

public class main {
    public static void main (String[] args) {

        int[] A = {3, 8, 1, 0, 2, 9, 11, 7};
        int[] B = {9, 17, 13, 3, 6, 5};

        int[] result = intersection(A, B);
        System.out.println(Arrays.toString(result));

    }

    static int[] intersection (int[] A, int[] B) {

        HashSet<Integer> a = new HashSet<>();
        HashSet<Integer> b = new HashSet<>();

        for (int i=0; i<A.length; i++) {
            a.add(A[i]);
        }

        for (int i=0; i<B.length; i++) {
            b.add(B[i]);
        }

        ArrayList<Integer> arr = new ArrayList<>();
        for (int i=0; i<B.length; i++) {
            if (a.contains(B[i]) && b.contains(B[i])) {
                arr.add(B[i]);
            }
        }

        int[] result = new int[arr.size()];
        for (int i=0; i<arr.size(); i++) {
            result[i] = arr.get(i);
        }

        return result;

    }

}
