package assignment_1;
// 25. Find the transpose of a matrix.
public class Question_25 {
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
		  
		  int transpose [][] = new int[3][3];
		  for(int i=0; i<transpose.length; i++ )
			{
				for(int j=0; j<transpose.length; j++)
				{
					transpose[i][j] = arr[j][i];
				}
			}
		  
		  System.out.println("Transpose Matrix : ");
		  for(int i=0; i<transpose.length; i++ )
			{
				for(int j=0; j<transpose.length; j++)
				{
					System.out.print(transpose[i][j] + " ");
				}
				System.out.println();
			}
			
		  
		 
	}


}
