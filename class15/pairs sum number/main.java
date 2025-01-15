//given an array and a target number, return the number of pairs having sum = target
import java.util.*;

public class main {
    public static void main (String[] args) {
        int[] A = {2,3,7,5,4,5,6,8,6};
        int B = 10;
        System.out.println(solve(A, B));

    }

    static int solve (int[] A, int B) {

        int result = 0;

        HashMap<Integer, Integer> map = find_frequencies(A);
        for (int num : A) {
            int tmp = B-num;
            if (map.containsKey(tmp)) {
                result += map.get(tmp);
            }
        }

        return result;

    }

    static HashMap<Integer, Integer> find_frequencies (int[] A) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : A) {
            if (map.containsKey(num)) {
                int val = map.get(num);
                map.put(num, val+1);
            } else {
                map.put(num, 1);
            }
        }

        return map;

    }

}
