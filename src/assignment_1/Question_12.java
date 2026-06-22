package assignment_1;

import java.util.Scanner;

// 12. Find the sum of each column in a 2D array.
public class Question_12 {
	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  int count = 0;
		 
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.println("Enter the numbers: ");
					arr[i][j] = sc.nextInt();
				}
			}
		  
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.print( arr[i][j] + " ");
				}
				System.out.println();
			}
		  
		  for(int i=0; i<arr.length; i++ )
			{
			  	int sum = 0;
				for(int j=0; j<arr.length; j++)
				{
					
					sum = sum + arr[j][i];
					
				}
				
				System.out.println("Sum of "+(++count)+" Column "+sum);
			}
		  sc.close();
			
	}
}
