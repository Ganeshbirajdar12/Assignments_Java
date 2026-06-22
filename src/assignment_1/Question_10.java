package assignment_1;

import java.util.Scanner;

// 10. Calculate the average of all elements in a 2D array.
public class Question_10 {
	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		 
		  int sum = 0;
		  int count =0;
		 
		
			
			for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.println("Enter the numbers: ");
					arr[i][j] = sc.nextInt();
				}
			}
			
			for(int i=0; i<arr.length; i++)
			{
				for(int j=0; j<arr.length; j++)
				{
					sum = sum + arr[i][j];
					count +=1;
					System.out.print( arr[i][j] + " ");
				}
				System.out.println();
			}
			
			System.out.println("Average of all element : "+(sum/count));
			sc.close();
	}
}
