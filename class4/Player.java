package class4;

import java.util.Scanner;

public class Player {
    char symbol;

    Player(char symb){
        this.symbol = symb;
    }

    public void makeMove(Board board){
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int j = sc.nextInt();
        sc.close();
        board.set(i, j, this.symbol);

    }

    public void change(){
        if(this.symbol == 'X'){
            this.symbol = 'O';
        }
        else if(this.symbol == 'O'){
            this.symbol = 'X';
        }
    }
}
