package assignment_1;

import java.util.Scanner;

// 4. Count the total number of even and odd elements in a 2D array.
public class Question_4 {
	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  int odd_count = 0;
		  int even_count = 0;
			
			for(int i=0; i<3; i++ )
			{
				for(int j=0; j<3; j++)
				{
					System.out.println("Enter the numbers: ");
					arr[i][j] = sc.nextInt();
				}
			}
			
			for(int i=0; i<3; i++)
			{
				for(int j=0; j<3; j++)
				{
					if (arr[i][j] % 2 == 0)
					{
						even_count +=1;
					}
					
					else
					{
						odd_count +=1;
					}
				}
			}
			
			sc.close();
			System.out.println("Number of Even Element in array : "+even_count);
			System.out.println("Number of Odd Element in array : "+odd_count);
	}

}
