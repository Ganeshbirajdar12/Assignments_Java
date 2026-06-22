package assignment_1;
//2. Print all elements of a 2D array using nested for loops.

import java.util.Scanner;

public class Question_2 {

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
		
		for(int i=0; i<3; i++ )
		{
			for(int j=0; j<3; j++)
			{
				System.out.print(arr[i][j] + " ");
				
			}
			System.out.println();
		}
		
		sc.close();
	}
}
