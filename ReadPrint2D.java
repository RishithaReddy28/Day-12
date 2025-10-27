package com.fundamentals.arrays;
import java.util.*;
public class ReadPrint2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter rows: ");
		        int r = sc.nextInt();
		        System.out.print("Enter cols: ");
		        int c = sc.nextInt();
		        int[][] arr = new int[r][c];
		        System.out.println("Enter array elements:");
		        for(int i=0;i<r;i++){
		            for(int j=0;j<c;j++){
		                arr[i][j] = sc.nextInt();
		            }
		        }
		        System.out.println("2D Array:");
		        for(int i=0;i<r;i++){
		            for(int j=0;j<c;j++){
		                System.out.print(arr[i][j] + " ");
		            }
		            System.out.println();
		        }
		        sc.close();
		    }
}
