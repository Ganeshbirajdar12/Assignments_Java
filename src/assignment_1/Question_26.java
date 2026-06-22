package assignment_1;
// 26. Check whether two matrices are equal.
public class Question_26 {

	public static void main(String[] args) {
		int arr [][] = {{10,20,30},{40,50,60},{70,80,90}};
		int arr2 [][] = {{10,30,30},{40,50,60},{70,80,90}};
		boolean flag = true;
		
		  for(int i=0; i<arr.length; i++ )
			{
				for(int j=0; j<arr.length; j++)
				{
					if(arr[i][j] != arr2[i][j])
					{
						flag =false;
					}
				}
				
			}
		  if(flag)
		  {
			  System.out.println("two matrix are equals");
		  }
		  else
		  {
			  System.out.println("two matrix are not equals");
		  }
	}
}
