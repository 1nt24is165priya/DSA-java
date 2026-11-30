import java.util.*;
public class N_Queens1{

    public static boolean isSafe(char board[][], int row , int col){
        //straight up
        for(int i=row-1; i>=0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        //diagonal left up
        for(int i=row-1, j=col-1;i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        for(int i = row-1, j=col+1; i>=0 && j<board.length; i--,j++){
             if(board[i][j] == 'Q'){
                return false;
            }
        }

        return true;
    }


    public static boolean nQueens(char board[][], int row){
        if(row == board.length){
            count++;
            //printBoard(board);
            return true;
        }
        for(int j=0; j<board.length; j++){
            if(isSafe(board, row, j)){
            board[row][j] = 'Q';
            if(nQueens(board, row+1)){
                return true;
            }
            board[row][j] = 'x';    //Backtracking step
            }

        }
        return false;
    }

    public static void printBoard(char board[][]){
        System.out.println("_______Chess Board________");
        for(int i = 0; i<board.length; i++){
            for(int j = 0; j<board.length; j++){
                System.out.print(board[i][j] + " ");
            }
        
        
           System.out.println();
        }

    }


    static int count = 0;
    public static void main(String args[]){
        System.out.println("Enter the value of n: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        char board[][] = new char[n][n];
        for(int i = 0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j] = 'x';
            }
        }
        if(nQueens(board,0)){
        System.out.println("solutions is possible ");
        printBoard(board);
        }
        else{
        System.out.println("solutions is not possible ");
        
        }
        
    }
}