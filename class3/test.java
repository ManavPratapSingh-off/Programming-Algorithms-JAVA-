package class3;

public class test {
    public static void main(String[] args) {
        MyList list = new MyList();
        list.add(list, 34);
        list.add(list, 45);
        list.add(list, 56);
        list.add(list, 67);
        for (int i=0; i<list.len(); i++){
            System.out.print(list.arr[i]+" ");
        }
    }
}
