import java.util.*;

public class floor {
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        int q = sc.nextInt();
        int[] arr = {-5, 2, 3, 6, 9, 10, 11, 15, 18};
        int s=0;
        int e=arr.length-1;
        Integer ans = null;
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
                ans = tmp;
                break;
            }
            i++;
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println();

        if (ans != null) {
            System.out.println(ans);
        }
        else {
            System.out.println(arr[s]);
        }
        sc.close();
    }
}
