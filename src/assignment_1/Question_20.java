package assignment_1;

import java.util.Scanner;

// 20. Count the frequency of a given number.
public class Question_20 {

	public static void main(String[] args) {
		int arr [][] = new int [3][3];
		  Scanner sc = new Scanner(System.in);
		  int num, freq = 0;
		  
		  
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.println("Enter the numbers: ");
					arr[i][j] = sc.nextInt();
				}
			}
		  
		  System.out.print("Enter Number to count frquency :");
		  num = sc.nextInt();
		  
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					
					if(arr[i][j] == num )
					{
						freq +=1;
					}
				}
			}
		  
		  System.out.println("Frequency of Given Number is : "+freq);
		  sc.close();
		  
	}  
}
