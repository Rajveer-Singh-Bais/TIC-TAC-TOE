public class UC5 {
    static char board[][]={
        {'_','_', '_'},
        {'_','_', '_'},
        {'_','_', '_'}
    };
    public static void main(String arg[]){
        System.out.println(isValidMove(1,1));
    }
    static boolean isValidMove(int row, int col){
        if (row>2||row<0||col>2||col<0){
            return false;
        }else{
            System.out.println("Target cell is "+ board[row][col]);
            return true;
        }
    }

}