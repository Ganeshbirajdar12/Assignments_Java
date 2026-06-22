package assignment_1;

import java.util.Scanner;

//Count the positive, negative, and zero elements in a 2D array.
public class Question_9 {

	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  int positive_count = 0;
		  int negative_count = 0;
		  int zero_count = 0;
		 
		
			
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
					if(arr[i][j] > 0)
					{
						positive_count +=1;
					}
					else if(arr[i][j] == 0)
					{
						zero_count +=1;
					}
					else {
						negative_count +=1;
					}
				}
			}
			
			System.out.println("Count of Positive Element in 2D Array : "+positive_count);
			System.out.println("Count of Zero Element in 2D Array : "+zero_count);
			System.out.println("Count of Negative Element in 2D Array : "+negative_count);
			sc.close();
			
			
			
	}
}
