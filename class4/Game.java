package class4;
import java.util.Scanner;


public class Game {
    Board board;
    Player player1;
    Player player2;

    public Game(int size){
        this.board = new Board(size);
        player1 = new Player('X');
        player2 = new Player('O');
    }

    public void launch(){
        int turns = this.board.size * this.board.size;

        Player currentPlayer = player1;
        this.board.print();
        while(turns>0){
            currentPlayer.makeMove(this.board);
            turns--;
            if(check(turns)) System.out.println(currentPlayer.symbol+" wins the game!");
            else this.board.print();
            if(turns<=0){
                System.out.println("The game ended in a draw!");
                break;
            }
            currentPlayer.change();
            currentPlayer.makeMove(this.board);
            turns--;
            if(check(turns)) System.out.println(currentPlayer+" wins the game!");
            else this.board.print();
            if(turns<=0){
                System.out.println("The game ended in a draw!");
                break;
            }
            
            

        }
    }

    

    public void set(int i, int j, char Symb){
        this.board.board[i][j] = Symb;
        print();
    }

    public void print(){
        for(int i=0; i<this.board.size; i++){
            for(int j=0; j<this.board.size; j++){
                System.out.print(this.board.board[i][j]+" ");
            }
            System.out.println();
        }
    }

    public boolean check(int turns){
        if(turns!=0 && turns<(2*this.board.size - 1)){
            if(forRows()) return true;
            else if(forColumns()) return true;
            else return false;
        }

        else return false;
        
    }

    public boolean checkRow(int i){
        
            char tmp = this.board.board[i][0];
            int counter = 0;
            for(int j=1; i<this.board.size; i++){
                if(tmp == this.board.board[i][j]){
                    counter++;
                }
            }
            if(counter == (this.board.size - 1)) return true;
            else return false;
        
        
    }

    public boolean checkColumn(int j){
        
            int counter = 0;
            char tmp = this.board.board[0][j];
            for(int i=1; i<this.board.size; i++){
                if(tmp == this.board.board[i][j]){
                    counter++;
                }
            }
            if(counter == (this.board.size - 1)) return true;
            else return false;
        
    }

    public boolean forRows(){
        int counter = 0;
        for(int i=0; i<this.board.size; i++){
            
            if(checkRow(i)) counter++;
        }
        if(counter>0)return true;
        else return false;
    }

    public boolean forColumns(){
        int counter = 0;
        for(int i=0; i<this.board.size; i++){
            
            if(checkColumn(i)) counter++;
        }
        if(counter>0)return true;
        else return false;
    }





}
