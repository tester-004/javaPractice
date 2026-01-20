package concepts;

public class Const_Chaining {
	
	//Constructor chaining is the process of calling one constructor from another constructor within the same class 
	//---or from a parent class.
	//it is used to calls another constructor in the same class
	//this must be the first statement
	//this keyword is used in current class
	//Execution starts from last called constructor
	
	int a;
	
	Const_Chaining()
	{
		this("Jain");
		System.out.println("Default Constructor");
	}
	
	Const_Chaining(String a)
	{
		this(5,10);
		System.out.println(a);
	}
	
	Const_Chaining(int x, int b)
	{
		System.out.println(x + " and " + b);
		this.a =500;//instance variable
		System.out.println("Initialize instance variable : " + a);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Const_Chaining obj = new Const_Chaining();
	}

}
