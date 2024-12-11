
package class3;
import java.util.*;

public class MyList {
    
    int[] arr = new int[2];

    public int[] add(int pos, int idx, int n){
        if(pos>=this.arr.length){
            int l = this.arr.length;
            int size = 0;
            for(int i=l; i<=pos; i*=2){
                size = i*2;
            }
            int[] newArr = new int[size];
            for(int i=0; i<this.arr.length; i++){
                newArr[i] = this.arr[i];
            }
            newArr[idx] = n;
            return newArr;
        }
        else{
            this.arr[idx] = n;
            return arr;
        }
    }

    public int get(int idx){
        return this.arr[idx];
    }
}

// class test{
//     public static void main(String args[]){
//         MyList list = new MyList();
//         Scanner sc = new Scanner(System.in);
//         System.out.print("How many numbers do you want to append : ");
//         int t = sc.nextInt();
//         System.out.print("Enter input in this way : 'index'  'value'");
//         for(int i=t; i>0; i--){
//             int idx = sc.nextInt();
//             int val = sc.nextInt();
//             list.add(t, idx, val);
//         }
//         for(int i=0; i<t; i++){
//             System.out.print(list.get(i)+" ");
//         }        

//     }
// }

