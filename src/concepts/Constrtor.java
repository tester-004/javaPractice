package concepts;

public class Constrtor {
	
	//A constructor is a special member of a class used to initialize instance variables. 
	//--It is called automatically when an object is created.
	//no return type (not even void)
	//same as class name
	//used to initialized the instance variable of a class
	//it is automatically execute when object is created
	//Can be overloaded
	
	int a;
	int b;
	int c;
	
	Constrtor()               
	{
		System.out.println("Hello");
		a= 5;
		b=2;
		c=a-b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constrtor obj = new Constrtor();
	}

}
