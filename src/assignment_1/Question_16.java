package assignment_1;

import java.util.Scanner;

// 6. Count the elements divisible by both 3 and 5.
public class Question_16 {
	
	public static void main(String[] args) {
		
	
		  int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  int count = 0;
		  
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
					
					if(arr[i][j]%3 == 0 && arr[i][j]%5 == 0)
					{
						count +=1;
					}
					
				}
				
			}
		  System.out.println("Count of elements divisible by both 3 and 5. : "+count);
		  sc.close();
	}
}
