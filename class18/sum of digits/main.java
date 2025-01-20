//return sum of digits using recursion
import java.util.*;

public class main {
    
    public static void main (String[] args) {
        System.out.println(sum_digit(-2851));
    }
 
    static int sum_digit (int A) {
        A = Math.abs(A);
        if (A/10 == 0) return A;
        return A%10 + sum_digit(A/10);
    }

}
