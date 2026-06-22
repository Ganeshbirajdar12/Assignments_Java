package assignment_1;
// 1. Create a 3×3 array, take input from the user, and display the matrix

import java.util.Scanner;

public class Question_1 {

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


