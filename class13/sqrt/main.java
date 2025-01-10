package class13.sqrt;

public class main {
    public static int solve (int A) {
        int s=1;
        int e=A;
        int result = 69;
        while (s<=e) {
            int idx = s+((e-s)/2);
            int val = idx * idx;
            if (val > A) {
                e=idx-1;
            } else if (val < A) {
                s = idx+1;
                result = idx;
            } else {
                return idx;
            }
        }
        return result;
    }

    public static void main (String[] args) {
        int A = 10;
        System.out.println(solve(A));
    }
}
