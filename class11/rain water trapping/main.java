import  java.util.ArrayList;

public class main {
    
    public static void main (String[] args) {

        int[] inp = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int N = inp.length;

        int entryPoint = inp[0];
        int entryIdx = 0;

        while (inp[entryIdx+1]>entryPoint && entryIdx+1<N) {
            entryPoint = inp[entryIdx+1];
            entryIdx++;
        }

        if (entryIdx!= N-1) {
            ArrayList<Integer> arr = new ArrayList<>();
            int exitPoint = 0;
            int exitIdx = entryIdx+1;

            while (inp[exitIdx] < entryPoint) {
                exitPoint = inp[exitIdx];
                exitIdx++;
                arr.add(exitPoint);
            }

            // if ()
        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        // for (int i=1; i<N; i++) {
        //     if (inp[i] > entryPoint) {
        //         entryPoint = inp[i];
        //         entryIdx = i;
        //     }
        //     else {
        //         break;
        //     }
        // }

        // if (entryPoint != inp[N-1]) {

        //     ArrayList<Integer> arr = new ArrayList<>();

        //     // int lowestPoint = 0;
        //     // int lowestIdx = 0;

        //     for (int i = entryIdx; i<N-1; i++) {
        //         if (inp[i+1] < inp[i]) {
        //             arr.add(inp[i+1]);
        //             // lowestPoint = inp[i+1];
        //             // lowestIdx = i+1;
        //         }
        //         else {
                    
        //         }
        //     }

            

        // }

    }

}
