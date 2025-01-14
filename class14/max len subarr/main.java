//given an array we have to find the max length such that no subarr of the length has a sum > target

public class main {
    
    public static void main (String[] args) {

        int[] A = {3, 3, 5, 4, 6, 3, 7, 2};
        int B = 20;

        System.out.println(solve(A, B));

    }

    static int solve (int[] A, int B) {


        int l = A.length;
        int s=1;
        int e=l;
        int result = 0;
        while(s<=e) {
            int idx = s+(e-s)/2;
            int tmp = check_max_sum(A, idx);
            if (tmp >= B) {

                //move left
                e = idx-1;

            } else if (tmp < B) {

                //move right
                s = idx+1;
                result = idx;

            }
        }

        return result;

    }

    static int check_max_sum (int[] A, int l) {

        int L = A.length;

        //making prefix sum
        int[] arr = make_sum_arr(A);

        int max_sum = arr[l-1];
        for(int i=1; i<(L-l+1); i++) {
            int tmp = arr[l-1+i]-arr[i-1];
            if (tmp > max_sum) {
                max_sum = tmp;
            }
        }

        return max_sum;

    }

    static int[] make_sum_arr (int[] A) {

        int[] result = new int[A.length];

        result[0] = A[0];
        for (int i=1; i<A.length; i++) {
            result[i] = A[i] + result[i-1];
        }

        return result;

    }

}
