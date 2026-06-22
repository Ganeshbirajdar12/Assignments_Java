package assignment_1;

import java.util.Scanner;

// 14. Find the smallest element in each column of a 2D array.
public class Question_14 {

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
			  	int smallest = arr[0][i];
			  	
			  	
				for(int j=0; j<arr.length; j++)
				{
					 
					if(arr[j][i] < smallest)
					{
						 smallest = arr[j][i];
					}
					
					
				}
				
				System.out.println("Smallest number of column"+(++count)+" is "+smallest);
			}
		  sc.close();
}
}
