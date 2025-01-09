//you are given a sorted array after rotating it anonymous times, find a target value and return the index of it in the array. 

public class main {
    public static int solve (int[] A, int B) {
        int l = A.length;
        if (B == A[0]) return 0;
        int s=0;
        int e=l-1;
        int pivot = 69;
        int pIdx = 106;
        while (s<=e) {
            int idx = s+((e-s)/2);
            int val = A[idx];
            if (val > A[0]) {
                s=idx+1;
            } else if (val <A[0]) {
                e=idx-1;
            }
            pivot = val;
        }
        pIdx = e;
        if (B == pivot) return pIdx;
        if (B > A[0]) {
            s=0;
            e=pIdx-1;
            while (s<=e) {
                int idx = s+((e-s)/2);
                int val = A[idx];
                if (B > val) {
                    s = idx+1;
                } else if (B < val) {
                    e = idx-1;
                } else {
                    return idx;
                }
            }
        } else if (B < A[0]) {
            s=pIdx;
            e=l-1;
            while (s<=e) {
                int idx = s+((e-s)/2);
                int val = A[idx];
                if (B > val) {
                    s = idx+1;
                } else if (B < val) {
                    e = idx-1;
                } else {
                    return idx;
                }
            }
        }
        return -1;
    }   
    
    public static void main (String[] args) {
        int[] A = {4,5,8,10,12,1,2,3};
        int[] B = {10,4,1};
        for (int i=0; i<B.length; i++) {
            System.out.print(solve(A, B[i])+" ");
        }
        System.out.println();
    }
}
