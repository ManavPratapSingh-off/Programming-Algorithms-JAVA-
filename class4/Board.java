package class4;

public class Board {
    char[][] board;
    int size;

    Board(int n){
        this.size = n;
        this.board = new char[n][n];
    }

    public void set(int i, int j, char sym){
        if(i<0 || j<0 || i>this.size || j>this.size || this.board[i][j]=='X' || this.board[i][j]=='O'){
            System.out.println("Oops! Invalid Move. Try again.");
            
        }
        else{
            this.board[i][j] = sym;
        }
    }
    
    public void print(){
        for(int i=0; i<this.size ; i++){
            for(int j=0; j<this.size ; j++){
                this.board[i][j] = '_';
                System.out.print(this.board[i][j]+" ");
            }
            System.out.println();
        }
    }
}
