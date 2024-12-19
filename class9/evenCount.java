package DSA.class9;
import java.util.Scanner;

public class evenCount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        for (int i=0; i<N; i++){
            A[i] = sc.nextInt();
        }
        int[] psArr = new int[N];
        int count = 0;
        for (int i=0; i<N; i++){
            if (A[i]%2 == 0){
                
                count++;
                psArr[i] = count;
            }
            else if (i>0){
                psArr[i] = psArr[i-1];
            }

        }

        int Q= sc.nextInt();
        for (int q=0; q<Q; q++){
            int s = sc.nextInt();
            int e = sc.nextInt();
            if (s>0){
                System.out.print(psArr[e]-psArr[s-1]+" ");
            }
            else {
                System.out.print(psArr[e]+" ");
            }
        }
    }
    
}
