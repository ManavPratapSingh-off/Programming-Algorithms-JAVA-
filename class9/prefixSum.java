package DSA.class9;
import java.util.Scanner;

public class prefixSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        for (int i=0; i<N; i++){
            A[i] = sc.nextInt();
        }
        int[] prefixSumArr = new int[N];
        prefixSumArr[0] = A[0];
        for (int i=1; i<N; i++){
            prefixSumArr[i] = prefixSumArr[i-1]+A[i];
        }
        int Q = sc.nextInt();
        for (int q=0; q<Q; q++){
            int s = sc.nextInt();
            int e = sc.nextInt();
            if (s>0){
                System.out.print(prefixSumArr[e]-prefixSumArr[s-1]+" ");
            }
            else {
                System.out.print(prefixSumArr[e]+" ");
            }

            // int sum = 0;
            // for (int k=s; k<=e; k++){
            //     sum += A[k];
            // }
            // System.out.print(sum+" ");



        }
        System.out.println();
    }
}
