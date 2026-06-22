package assignment_1;

import java.util.Scanner;

//Find the sum of all elements in a 3×3 array.
public class Question_3 {

  public static void main(String[] args) {
	  int arr [][] = new int [3][3];
	  Scanner sc = new Scanner(System.in);
	  int sum = 0;
		
		for(int i=0; i<3; i++ )
		{
			for(int j=0; j<3; j++)
			{
				System.out.println("Enter the numbers: ");
				arr[i][j] = sc.nextInt();
			}
		}
		
		for( int i=0; i<3; i++)
		{
			for (int j=0; j<3; j++)
			{
				sum = sum + arr[i][j];
			}
		}
		
		System.out.println("Sum of All element : "+sum);
		sc.close();
}
}
