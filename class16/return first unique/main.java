//given an arr return the first unique element.
import java.util.*;

public class main {
    
    public static void main (String[] args) {
        int[] A = {3,1,2,1,5,6,2,3};
        System.out.println(solve(A));
    }

    static int solve (int[] A) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : A) {
            if (map.containsKey(num)) {
                int tmp = map.get(num);
                map.put(num, tmp+1);
            } else {
                map.put(num, 1);
            }
        }

        int result = 0;

        for (int num : A) {
            if (map.get(num) == 1) {
                result = num;
                break;
            }
        }

        return result;

    }

}
