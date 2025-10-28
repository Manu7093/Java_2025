package fundamentals;

public class ConditionalStatements {

	public static void main(String[] args) {
		int a = 10;
		
		int b = 100;
		
        if(a<b) {
			System.out.println("true");
		}
		
		if(a>b) {
			System.out.println("False");
		} 
		
		if(a>b) {
			System.out.println("True");
		}else {
			System.out.println("False");
		}
		
		if(a>b) {
			System.out.println("True");
		}else if(a==b) {
			System.out.println("False");
		}else {
			System.out.println("No result");
		}
		
		if(a>b) {
			if(a==10) {
				System.out.println("True");
			}else {
				System.out.println("A value is not equal to 100");
			}
		}else {
			if(b==20) {
				System.out.println("False");
			}else {
				System.out.println("B Value is equal to 100");
			}
		}
		int value = 20;
		
		switch(value) {
		case 10:
			System.out.println(value);
			break;
		case 20:
			System.out.println(value);
			break;	
		default:
			System.out.println("No match found");
			break;
			
		}
        String str = "Hello";
		
		switch(str) {
		case "Hello":
			System.out.println(str);
			break;
		case "java":
			System.out.println(str);
			break;	
		default:
			System.out.println("No match found");
			break;
		}
        String str1 = "java";
		
		switch(str1) {
		case "Hello":
			System.out.println(str1);
			break;
		case "java":
			System.out.println(str1);
			break;	
		default:
			System.out.println("No match found");
			break;
		}
        String str2 = "jav";
		
		switch(str2) {
		case "Hello":
			System.out.println(str2);
			break;
		case "java":
			System.out.println(str2);
			break;	
		default:
			System.out.println("No match found");
			break;
		}	
		
		
			
		}
	

}
