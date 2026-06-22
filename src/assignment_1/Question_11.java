package assignment_1;

import java.util.Scanner;

// 11. Find the sum of each row in a 2D array.
public class Question_11 {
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
					
					sum = sum + arr[i][j];
					
				}
				
				System.out.println("Sum of "+(++count)+" Row "+sum);
			}
		  sc.close();
			
			
			
	}

}
