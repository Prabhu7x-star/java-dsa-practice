package LCArray;

import java.util.Scanner;

public class TransposeMatrix {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=sc.nextInt();
		int[][] matrix=new int[row][col];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				matrix[i][j]=sc.nextInt();
			}
		}
		int[][] matrix2=new int[col][row];
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				matrix2[j][i]=matrix[i][j];
			}
		}
		 for(int i = 0; i < col; i++) {
	            for(int j = 0; j < row; j++) {
	                System.out.print(matrix2[i][j] + " ");
	            }
	            System.out.println();
	        }

	        sc.close();
	}
}
