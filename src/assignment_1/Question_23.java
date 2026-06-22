package assignment_1;
// 23. Find the sum of the main and secondary diagonal elements.
public class Question_23 {
	public static void main(String[] args) {
		int arr [][] = {{10,20,30},{40,50,60},{70,80,90}};
		  int main_sum = 0;
		  int secondary_sum = 0;
		  
		  
		  System.out.println("Square Matrix");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		  
		 // System.out.println("main diagonal elements of a square matrix");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=i; j<=i; j++)
				{
					main_sum = main_sum +arr[i][j];
				}
				
			}
		  
		 // System.out.println("Secondary diagonal elements of a square matrix");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=arr.length-1-i; j>=arr.length-1-i; j--)
				{
					secondary_sum += arr[i][j]; 
				}
				
			}
		  
		  System.out.println("sum of the Main diagonal : "+main_sum);
		  System.out.println("sum of the Secondary diagonal : "+secondary_sum);
		 
	}

}
