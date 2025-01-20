//given a and n return a^n
import java.util.*;

public class main {
    
    public static void main (String[] args) {
        System.out.println(to_the(2, 5));
    }

    static int to_the (int base, int exponent) {
        if (exponent == 1) return base;
        return base*to_the(base, exponent-1);
    }

}
