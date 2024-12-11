
package class3;

public class MyList {
    
    public Integer[] arr;

    public MyList(){
        this.arr = new Integer[2];
    }

    public int len(){
        return this.arr.length;
    }

    public Integer[] add(MyList list, Integer n){
        Integer bound = list.arr[list.len()-1];
        if (!bound.equals(null)){
            Integer[] ans = new Integer[2*this.arr.length];
            for (int i=0; i<list.len(); i++){
                ans[i] = list.arr[i];
            }
            ans[list.len()] = n;
            return ans;
        }
        else {
            
            for (int i=0; i<list.len(); i++){
                if (list.arr[i].equals(null)){
                    list.arr[i] = n;
                    break;
                }
            }
            return list.arr;
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        // if(pos>=this.arr.length){
        //     int l = this.arr.length;
        //     int size = 0;
        //     for(int i=l; i<=pos; i*=2){
        //         size = i*2;
        //     }
        //     int[] newArr = new int[size];
        //     for(int i=0; i<this.arr.length; i++){
        //         newArr[i] = this.arr[i];
        //     }
        //     newArr[idx] = n;
        //     return newArr;
        // }
        // else{
        //     this.arr[idx] = n;
        //     return arr;
        // }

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

    // }
// }

