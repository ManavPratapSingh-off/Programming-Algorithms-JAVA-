//an array where every element has a duplicate one except one element, return the unique element.

public class main {
    public static int solve (int[] A) {
        int l = A.length;
        if (l%2==0) return -1;
        if (A[0]!=A[1]) return 0;
        if (A[l-1]!=A[l-2]) return l-1;
        int s=2;
        int e=l-3;
        while (s<=e) {
            int idx=s+((e-s)/2);
            int val = A[idx];
            if (A[idx] == A[idx-1]) {
                if (idx%2==0) {
                    e=idx-2;
                } else {
                    s=idx+1;
                }
            } else if (A[idx] == A[idx+1]) {
                if (idx%2==0) {
                    s=idx+2;
                } else {
                    e=idx-1;
                }
            } else return idx;
        }
        return -2;
    }    

    public static void main (String[] args) {
        int[] A = {8,8,7,7,5,5,6,1,1};
        System.out.println(solve(A));
    }
}
