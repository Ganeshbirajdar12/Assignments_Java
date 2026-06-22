package assignment_1;

import java.util.Scanner;

// 8. Print only the odd numbers from a 2D array.
public class Question_8 {
	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		 
		
			
			for(int i=0; i<3; i++ )
			{
				for(int j=0; j<3; j++)
				{
					System.out.println("Enter the numbers: ");
					arr[i][j] = sc.nextInt();
				}
			}
			System.out.print("\n even numbers from a 2D array : ");
			
			for( int i=0; i<3; i++)
			{
				for( int j=0; j<3; j++)
				{
					if(arr[i][j]%2 == 1)
					{
						System.out.print(arr[i][j] +" ");
					}
					
				}
			}
			sc.close();
			
	}

}
