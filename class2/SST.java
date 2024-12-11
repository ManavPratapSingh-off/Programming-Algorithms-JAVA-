package class2;
import java.util.HashMap;


public class SST extends Student {

    private String icp, wd, dm, eng = "A*";
    List list;
    
    SST(String name, String roll, String email){
                super(name, roll, email);
                this.list = new List(7);
                list.add(0, "A*");
                list.add(1, "A");
                list.add(2, "B");
                list.add(3, "C");
                list.add(4, "D");
                list.add(5, "E");
                list.add(6, "F");
            }
        
            

        
            // List list = new List(7);
            // list.add(0, "A*");
            // list.add(1, "A");
            // list.add(2, "B");
            // list.add(3, "C");
            // list.add(4, "D");
            // list.add(5, "E");
            // list.add(6, "F");
        
            public void seticpgrade(String grade){
                if(list.contains(grade)){
                    this.icp = grade;}
            }
            public void setwdgrade(String grade){
                if(list.contains(grade)){
                    this.wd = grade;}
            }
            public void setdmgrade(String grade){
                if(list.contains(grade)){
                    this.dm = grade;}
            }
            public void setenggrade(String grade){
                if(list.contains(grade)){
                    this.eng = grade;}
            }
        
            public double getrating(String str){
        
                HashMap<String, Double> map = new HashMap<>();
                map.put("A*", 10.0);
                map.put("A", 9.0);
                map.put("B", 8.0);
                map.put("C", 7.0);
                map.put("D", 6.0);
                map.put("E", 5.0);
                map.put("F", 4.0);
        
                return map.get(str);
        
            }
        
            public double getcgr(){
                double icp = getrating(this.icp);
                double wd = getrating(this.wd);
                double dm = getrating(this.dm);
                double eng = getrating(this.eng);
        
                double avg = icp*4 + wd*3 + dm*3 + eng*2;
        
                return avg/12.0;
        
            }
}
