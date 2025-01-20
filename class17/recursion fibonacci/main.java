

public class main {
    public static void main (String[] args) {
        int N = 7;
        System.out.println(fibonacci_num(N));
    }   
    
    static int fibonacci_num (int N) {
        if (N<=2) return 1;
        return fibonacci_num(N-1)+fibonacci_num(N-2);
    }

}
