public class classes{
    public static void main(String[] args) {
        student s1 = new student("Aman", "aman@email.com");
        // s1.name = "Aman";
        // s1.email = "aman@email.com";
        s1.phone = "99xxx";
        s1.age = 18;

        student s2 = new student("Naman", "naman@email.com"
        );
        // s2.name = "Naman";
        // s2.email = "naman@email.com";
        s2.phone = "88xxx";
        s2.age = 17;

        if(s1.age == s2.age){
            System.out.println("Both "+s1.name+" and "+s2.name+" possess natural powers.");
        }

        else{
            System.out.println(false);
        }
        
    }
}

class student{
    String name;
    String email;
    String phone;
    int age;

    //customised constructor : 
    student(String n, String e){
        name = n;
        email = e;
    }                        //now the by-default constructor function given to us will throw an error
}