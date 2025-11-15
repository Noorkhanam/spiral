import java.util.Scanner;

public class spiralMatrix {
    static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();


        }
    }

    static void printSpiralOrder(int[][] matrix, int r, int c) {
  int topRow=0,bottomRow =r-1,leftCol =0,rightCol=c-1;
  int totalElent=0;
  while(totalElent < r*c){
      for(int j=leftCol; j<= rightCol;j++){
          System.out.print(matrix[topRow][j]);
          totalElent++;
      }
      topRow++;
      for(int i=topRow;i<=bottomRow;i++){
          System.out.print(matrix[i][rightCol]+" ");
          totalElent++;
      }
      rightCol--;
      for(int j=rightCol;j>=leftCol;j--){
          System.out.println(matrix[bottomRow][j]+" ");
          totalElent++;
      }
      bottomRow--;
      for(int i=bottomRow;i>=topRow;i--){
          System.out.println(matrix[i][leftCol]);
          totalElent++;
      }
      leftCol++;

  }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of rows and coloumn of matrix");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] matrix = new int[r][c];
        int totalElements = r * c;
        System.out.println("Enter" + totalElements + "values");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Input Matrix");
        printMatrix(matrix);
        System.out.println("spiral order");
        printSpiralOrder(matrix,r,c);


    }

}


