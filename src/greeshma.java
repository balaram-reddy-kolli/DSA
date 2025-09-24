import java.util.*;
public class greeshma {
    public static void main(String[] args){
        char[][] board=new char[][]{{'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}};
        if(solve(board)){
            display(board);
        }
        else{
            System.out.println("cannot be solved");
        }
    }
    public static boolean solve(char[][] board){
        int n=board.length;
        int r=-1;
        int c=-1;
        boolean isLeft=true;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='.'){
                    r=i;
                    c=j;
                    isLeft=false;
                    break;
                }
            }
            if(isLeft==false){
                break;
            }
        }
        if(isLeft){
            return true;
        }
        for(int i=1;i<=9;i++){
            if(isSafe(board,r,c,i)){
                board[r][c]=(char) ('0'+i);
                if(solve(board)){
                    return true;
                }
                else{
                    board[r][c]='.';
                }
            }
        }
        return false;
    }
    public static boolean isSafe(char[][] board,int r,int c,int num){
        int n=board.length;
        for(int i=0;i<n;i++){
            if((int)board[r][i]=='0'+num){
                return false;
            }
        }
        for(char[] a:board){
            if((int) a[c]=='0'+num){
                return false;
            }
        }
        int sqrt=(int) (Math.sqrt(board.length));
        int start=r-(r%sqrt);
        int end=c-(c%sqrt);

        for(int i=start;i<start+sqrt;i++){
            for(int j=end;j<end+sqrt;j++){
                if((int) board[i][j]=='0'+num){
                    return false;
                }
            }
        }
        return true;
    }
    public static void display(char[][] board){
        for(char a[] : board){
            for(char b : a){
                System.out.print(b+" ");
            }
            System.out.println();
        }
    }
}
