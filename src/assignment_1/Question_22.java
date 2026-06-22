package assignment_1;
//22. Print the secondary diagonal elements of a square matrix.
public class Question_22 {

	public static void main(String[] args) {
		int arr [][] = {{10,20,30},{40,50,60},{70,80,90}};
		  
		  
		  
		  System.out.println("Square Matrix");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		  
		  System.out.println("Secondary diagonal elements of a square matrix");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=arr.length-1-i; j>=arr.length-1-i; j--)
				{
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		 
	}
}
