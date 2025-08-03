import java.util.Scanner;

public class array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s=new Scanner(System.in);
		int a[]= new int[6];
		int i=0,j=0;
		for(i=1;i<=3;i++)
		{
			 System.out.print(i+" number : ");
		     a[i]=s.nextInt();
		}
	   for(j=1;j<=3;j++)
	    {
	     System.out.print(j+" number : ");
	     a[j]=s.nextInt();
		}
	int d=a[0];
	   for(i=1;i<=3;i++)
		{ 
		  for(j=1;j<=3;j++)
	     {
        	if(a[i]==a[j]) 
        	{
        		d=a[i];
            }
	     }
		}
		
		 System.out.println(d);  	 
    
	}

}
