import java.util.*;

public class main {

    public static void main (String[] args) {
        System.out.println(solve("amagama", 0, 7));
    }

    static boolean solve (String A, int s, int e) {
        if (A.charAt(e)!=A.charAt(s)) return false;
        s++;
        e--;
        if (s>e) return true;
        boolean result = solve(A, s, e);
        return result;
    }
    
}
