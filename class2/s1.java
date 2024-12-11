package class2;
// import class2.SST;

public class s1 {
    public static void main(String args[]){
        SST s1 = new SST("Arv", "23BCS10000", "arv@sst.com");
        s1.seticpgrade("A");
        s1.setwdgrade("A");
        s1.setdmgrade("B");
        double marks = s1.getcgr();
        System.out.println(marks);
    }
}
