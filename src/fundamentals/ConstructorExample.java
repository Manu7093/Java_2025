package fundamentals;

public class ConstructorExample {
	
//	static int a;
//	static int b;
	static String a;
	static int b;
	
	char c; //without static
	float d; //without static
	
//	public ConstructorExample() {
//		a = "Hello";
//	    b = 200;
//	    c = 'M';
//      d = 10.5f;

		
//	}
	
	public ConstructorExample(String a, int b, char c, float d) {
		this.a = a;
		this.b = b;
		this.c = c;
		this.d =d;
	}
	
	public static void addition(int a , int b) {
		
//		static int c = 10;
//		static int d = 20;
		
		System.out.println(a);
		System.out.println(b);
	}
	
	public void subtraction(int a , int b) {
		
		System.out.println(a);
		System.out.println(b);
	} 

	public static void main(String[] args ) {
//		ConstructorExample();
		System.out.println(a);
		System.out.println(b);
		
//		System.out.println(c); // we cannot print the values without static variable 
//		System.out.println(d); // we cannot print the values without static variable 
		
		addition(100,200);
		
//		substraction(200,300); it allocates memory one time
		
		int a = 1000;
		
		ConstructorExample consEX = new ConstructorExample("Hello", 200, 'M', 10.5f); 
		// it allocates memory for instance variable and also it initializes global variables
		System.out.println(consEX);
		System.out.println(consEX.c);
		System.out.println(consEX.d);
		consEX.subtraction(200,300);

	    ConstructorExample consEX2 = new ConstructorExample("Hi", 300, 'A', 20.5f);
	    System.out.println(ConstructorExample.a);
		System.out.println(b);
		System.out.println(consEX2.c);
		System.out.println(consEX2.d);
		
	}
	    
	    

}
