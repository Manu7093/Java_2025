package fundamentals;

public class LoopingStatements {
	
	public static void printTables(int number){
		for(int i=1; i<=10; i++) {
		 System.out.println(number +" X "+i+"=" +(i*number));
	}
		
		
	}

	 public static void main(String[] args) {
		
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
//		System.out.println("Hello Java");
		
//		for(int i=0; i<10;) {
//			System.out.println("Hello Java");
//			i++;
//		}
		
		for(int i=0; i<10; i++) {
			System.out.println("Hello Java");
			
		}
//		for(int i=0; i<15; i++) {
//			System.out.println(1990 +" X "+i+"=" +(i*1990));
//		}
		
		printTables(10);
		
        for(int i=0; i<5; i++) {
			for(int j=0; j<=i; j++) {
				System.out.print(" * ");
			}
			
			System.out.println(" ");
				
			}
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(i+" ");
			}
			
			System.out.println(" ");
				
			}
		int a =1;
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(a+" ");
			    a++;	
			}
			
			System.out.println(" ");
				
			}
		
		int b =1;
		for(int i=2; i<=10; i++) {
			for(int j=2; j<=i; j++) {
				System.out.print(b+" ");
			    b++;	
			}
			
			System.out.println(" ");
				
			}
		int c =1;
		for(int i=1; i<=10; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(c+" ");
			    c++;	
			}
			
			System.out.println(" ");
				
			}
		int d =15;
		for(int i=5; i>=1; i--) {
			for(int j=1; j<=i; j++) {
				System.out.print(d+" ");
			    d--;	
			}
			
			System.out.println(" ");
				
			}
		System.out.println("-----------------------------------");
		int p = 11;
		while(p<=10) {   
//		    System.out.println(p);
		    p++;
		    if(p<6) {
//		    	break; (you can break the loop with the breaking statement)
		    	continue;
		    	
		    }
		    System.out.println(p);
		}
		
		System.out.println("-----------------------------------");
		
		int x = 1;
		
		do {
			System.out.println(x);
			x++;
			
		}while(x<=10);

		
			
			
		}
			
		

	}


