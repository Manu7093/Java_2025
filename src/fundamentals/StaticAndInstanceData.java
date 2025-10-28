package fundamentals;

public class StaticAndInstanceData {
	
	int a = 100; // memory not allocated from JVM
	static int b = 200; // memory will be allocated by JVM while loading the class
	                    // JVM can allocate the memory only one time 
	
	public StaticAndInstanceData() {
		
	}
	
	public void display1() {
		System.out.println(a);
	}
	
	public static void display2() {
		System.out.println(b);
	}
	
	public void display3() {
		System.out.println(this.a);// if you have any instance we have this keyword
		this.display1();
		System.out.println(StaticAndInstanceData.b); // if you have any static data we can access the class name
		StaticAndInstanceData.display2();
		
//		System.out.println(c); // local variable of main method
	}
	
	public void display4() {
		System.out.println(StaticAndInstanceData.b); // if you have any static data we can access the class name
		StaticAndInstanceData.display2();
//		this.a; // Instance data cannot access in static methods
//		this.display1(); // Instance data cannot access in static methods
		
		StaticAndInstanceData staticIns1 = new StaticAndInstanceData();
	}

	public static void main(String[] args) {
		
//		System.out.println(a); // can not access memory not allocated
		
		System.out.println(b); // can access memory allocated by JVM
		
		
		StaticAndInstanceData staticIns1 = new StaticAndInstanceData();
		StaticAndInstanceData staticIns2 = new StaticAndInstanceData();
		StaticAndInstanceData staticIns3 = new StaticAndInstanceData();
		
		System.out.println(staticIns1);
		System.out.println(staticIns1.a);

//		display1(); // instance method
		
		staticIns1.display1();
		
		display2(); // static method
		
		System.out.println("--------------------------------------");
		
		staticIns1.a = 300;
		staticIns1.display1(); //300
		staticIns2.display1(); // print the value by default//100
		staticIns3.display1(); // print the value by default//100
		
		System.out.println(staticIns1.b);
		staticIns1.display2();
		
		System.out.println(staticIns2.b);
		staticIns2.display2();
		
		System.out.println(staticIns3.b);
		staticIns3.display2();
		
		staticIns1.b = 400;
		staticIns1.display2();
		staticIns2.display2(); 
		staticIns3.display2();
		
		System.out.println("--------------------------Acess static instance");
		System.out.println(StaticAndInstanceData.b);
		
		StaticAndInstanceData.display2();
		
		int c = 500;
        System.out.println(c);
        
//        this.display(); // this keyword we cannot use inside static method
	}
	

}
