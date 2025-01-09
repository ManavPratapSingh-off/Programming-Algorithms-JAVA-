
public class main {
    public static int solve (int[] A) {
        int l = A.length;
        if (A[0]<A[1]) return 0;
        if (A[l-1]<A[l-2]) return l-1;
        int s=1;
        int e=l-2;
        while (s<=e) {
            int idx = s+((e-s)/2);
            int val = A[idx];
            if (val < A[idx+1] && val<A[idx-1]) {
                return idx;
            } else if (val < A[idx+1]) {
                e=idx-1;
            } else {
                s=idx+1;
            }
        }
        return -1;
    }

    public static void main (String[] args) {
        int[] A = {3,6,1,0,9,15,8};
        System.out.println(solve(A));
    }
}
