package class3;
import java.util.*;

public class test {
    public static void main(String args[]){
        // int[] arr = new int[2];
        // System.out.print(Arrays.toString(arr));

        MyList list = new MyList();
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers do you want to append : ");
        int t = sc.nextInt();
        System.out.print("Enter input in this way : 'index'  'value'");
        for(int i=t; i>0; i--){
            int idx = sc.nextInt();
            int val = sc.nextInt();
            list.add(t, idx, val);
        }
        for(int i=0; i<t; i++){
            System.out.print(list.get(i)+" ");
        } 
        sc.close();
    }
}
