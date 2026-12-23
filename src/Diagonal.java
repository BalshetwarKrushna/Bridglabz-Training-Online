public class Diagonal {
    public static void main(String[] args) {
        int rows = Integer.parseInt(args[0]);
        int col = Integer.parseInt(args[1]);
        int [][] arr = new int [rows][col];
        int k = 2;
        for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=Integer.parseInt(args[k]);
            }
        }
    }
}
