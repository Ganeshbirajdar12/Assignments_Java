package assignment_1;

import java.util.Scanner;

//5. Find the Smallest element in a 2D array.
public class Question_6 {

	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  int smallest = arr[0][0];
		
			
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
				for( int j=0; j<3; j++)
				{
					if(arr[i][j]<smallest)
					{
						smallest = arr[i][j];
					}
					
				}
			}
			
			System.out.println("Smallest Element is " +smallest);
			sc.close();
			
	}
}
