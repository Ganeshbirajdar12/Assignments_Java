package assignment_1;

import java.util.Scanner;

// 18. Print the matrix in reverse order.
public class Question_18 {

	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  
		  
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.println("Enter the numbers: ");
					arr[i][j] = sc.nextInt();
				}
			}
		  System.out.println("Before reverse ");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.print(arr[i][j]+" ");
					
				}
			System.out.println();
				
			}
		  System.out.println();
		  System.out.println("After reverse ");
		  for(int i=arr.length-1; i>=0; i-- )
			{
				for(int j=arr.length-1; j>=0; j--)
				{
					System.out.print(arr[i][j]+" ");
					
				}
			System.out.println();
				
			}
		  
		  sc.close();
	}
}
