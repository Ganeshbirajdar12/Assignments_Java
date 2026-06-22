package assignment_1;

import java.util.Scanner;

//5. Find the largest element in a 2D array.
public class Question_5 {

	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  int largest = 0;
		
			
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
					if(arr[i][j]>largest)
					{
						largest = arr[i][j];
					}
					
				}
			}
			
			System.out.println("Largest Element is " +largest);
			sc.close();
			
	}
}
