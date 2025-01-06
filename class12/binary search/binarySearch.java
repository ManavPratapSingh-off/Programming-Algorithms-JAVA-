
import java.util.*;

public class binarySearch {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();

        int[] arr = {22, 49, 34, 19, 67, 38, 58};
        int s=0;
        int e=arr.length-1;
        Arrays.sort(arr);
        int i=0;

        while (s!=e) {
            int tmpIdx = ((e-s)/2)+1;
            int tmp = arr[tmpIdx];
            if (tmp > q) {
                e=tmpIdx-1;
            }

            else if (tmp < q) {
                s = tmpIdx+1;
            }

            else {
                s = tmpIdx;
                e = tmpIdx;
            }
            i++;
            System.out.print(i+" ");
            
        }

        System.out.println(s);
        sc.close();
    }
}
