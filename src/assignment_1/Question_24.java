package assignment_1;
// 24. Check whether a matrix is an Identity Matrix.
public class Question_24 {

	public static void main(String[] args) {
		int arr [][] = {{1,0,0},{0,1,0},{4,0,1}};
		 boolean isOne = false;
		 boolean isZero = false;
		  System.out.println("Square Matrix");
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					System.out.print(arr[i][j] + " ");
				}
				System.out.println();
			}
		  
		 
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					if(i == j)
					{
						if(arr[i][j] == 1)
						{
							isOne = true;
						}
						else
						{
							isOne = false;
							break;
						}
					}
					else if(arr[i][j] == 0)
					{
						isZero = true;
					}
					else
					{
						isZero = false;
						break;
					}
					
				}
				
			}
		  if(isOne && isZero)
		  {
			  System.out.println("The Matrix is Identity Matrix");
		  }
		  else
		  {
			  System.out.println("The Matrix is not a  Identity Matrix");
		  }
		 
	}

}
