//given an array find the number of pairs such that A[i]=A[j] but i!=j
import java.util.*;

public class main {
    public static void main (String[] args) {
        int[] A = {3,5,2,3,6,5,5,2,3};
        
        System.out.println(solve(A));

    }

    static int solve (int[] A) {

        int result = 0;

        HashMap<Integer, Integer> frequency_table = find_frequencies ( A);
        for (int num : frequency_table.keySet()) {
            if (frequency_table.containsKey(num)) {
                int val = frequency_table.get(num);
                if (val > 2) {
                    int tmp = find_combinations(val, 2);
                    result += tmp;
                } else if (val == 2) {
                    result++;
                }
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

    static int find_combinations (int num, int base) {

        int result = 0;

        int num_factorial = factorial_of(num);
        int base_factorial = factorial_of(base);
        int tmp = factorial_of(num-base);

        result = num_factorial/(base_factorial*tmp);

        return result;

    }

    static int factorial_of (int val) {

        int result = 1;
        for (int i=2; i<=val; i++) {
            result *= i;
        }
        return result;

    }

}
