package assignment_1;

import java.util.Scanner;

// 19. Copy one 2D array into another using nested loops
public class Question_19 {
	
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
		  
		int arr2 [][] = new int[3][3];
		for(int i=0; i<arr2.length; i++ )
		{
			for(int j=0; j<arr2.length; j++)
			{
				
				arr2[i][j] = arr[i][j];
			}
		}
		
		for(int i=0; i<arr2.length; i++ )
		{
			for(int j=0; j<arr2.length; j++)
			{
				System.out.print(arr2[i][j] + " ");
			}
			System.out.println();
		}
		sc.close();
	}

}
