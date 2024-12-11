package class2;

public class List {
    int size;
    String[] arr;

    public List(int size){
        this.size = size;
        this.arr = new String[size];
    }

    public void add(int idx, String str){
        this.arr[idx] = str;
    }

    public boolean contains(String str){
        int count = 0;
        for(int i=0; i<this.size; i++){
            if(this.arr[i].equals(str)){
                count++;
            }
        }
        if(count>0) return true;
        else return false;
    }
}

class test{
    public static void main(String args[]){
        List list= new List(5);
        list.add(0, "A*");
    }
}
