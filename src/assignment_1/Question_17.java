package assignment_1;

import java.util.Scanner;

//17. Replace all negative numbers with zero
public class Question_17 {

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
		  
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.print(arr[i][j]+" ");
					
				}
			System.out.println();
				
			}
		  
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					if(arr[i][j]<0)
					{
						arr[i][j] = 0;
					}
				}
			
			}
		  System.out.println("After replacing negative with zero ");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.print(arr[i][j]+" ");
					
				}
			System.out.println();
				
			}
		  
		  sc.close();
		  
	}
}
