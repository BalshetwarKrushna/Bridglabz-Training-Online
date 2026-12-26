public class Gridrow {
    public static void main(String[] args) {
        int [][] matrix  ={{1,1,1},{1,0,1},{1,1,1}};
        int n =3;
        int [][] copy = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                copy[i][j]=matrix[i][j];
            }
        }
        for(int i=0;i<n;i++){
             for(int j=0;j<n;j++){
                 if(copy[i][j]==0){
                     MakeZero(i,j,matrix,n);
                 }
             }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }


    }
    static void MakeZero(int row,int col,int mat [][],int size){
        for(int i=0;i<size;i++){
            mat[row][i]=0;
        }
        for(int j=0;j<size;j++){
            mat[j][col]=0;
        }
    }
}
