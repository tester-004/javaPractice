package concepts;

public class Parameterized_Cons {
	
	// same name as class name
	// automatically executed when object is created
	// no return type (not even void)
	// constructors can be overloaded
	// parameters can differ by:
//	    1) number of arguments
//	    2) type of arguments
//	    3) order of arguments
	int x;
	double d;
	
	Parameterized_Cons()
	{
		x=10;
		System.out.println(x);
	}
	
	Parameterized_Cons(String a)
	{
		System.out.println(a);
	}
	
	Parameterized_Cons(String a, int b)
	{
		System.out.println(a +" and "+ b);
	}
	
	Parameterized_Cons(int b, String a)
	{
		System.out.println(b +" and "+ a);
	}
	
	Parameterized_Cons(int a, float b, double c)
	{
		d= b*a+c;
		System.out.println(d);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parameterized_Cons obj = new Parameterized_Cons();
		Parameterized_Cons obj1 = new Parameterized_Cons("Shashank");
		Parameterized_Cons obj2 = new Parameterized_Cons("Shashank", 50);
		Parameterized_Cons obj3 = new Parameterized_Cons(25,"Shashank");
		Parameterized_Cons obj4 = new Parameterized_Cons(4,5.67f,4.6d);

	}

}
