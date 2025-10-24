package methods;

public class M {
	
	/*
	 * Method ==> method is a group / block of code which take input from the
	 * 			  user, processed it, and gives output.
	 * 
	 * NOTE ==>  Method runs only when it called.
	 * 		==>  Code reusability.
	 * 
	 * ......................Method of Type ....................
	 * 1- pre define
	 * 2- user define
	 * 1 pre define
	 * 		- print();
	 * 		- sort();
	 * 		- nextInt();
	 * 		- sleep();
	 * 		- concate();
	 * 
	 * */

	
	public static void main(String[] args)//calling by jvm main method. 
	{
	  	
	int	r=sum(51,21);//calling
	System.out.println(r);
	}
	
	static int sum(int a, int b)
	{
		return a+b;
	}
}
