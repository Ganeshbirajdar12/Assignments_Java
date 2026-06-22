package assignment_1;

import java.util.Scanner;

// 15. Search for a given element in a 2D array and display its row and column index.
public class Question_15 {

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
		  System.out.println("Enter the Element you want to search");
		  int num = sc.nextInt();
		  boolean isFound = false;
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					
					if(arr[i][j] == num)
					{
						System.out.println("Element Found! at row "+i+" column "+j );
						isFound = true;
					}
					
				}
				
			}
		  if(!isFound)
		  {
			  System.out.println("Element is not Found!");
		  }
		  sc.close();
	}  
			
		  
}
