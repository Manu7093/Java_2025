package fundamentals;

public class Student {
	
	private static final String SatyaRamarao = null;
	String collegeName;
	String sname;
	int rollno;
	String qualification;
	
//	public Student() {
//		collegeName = " Pragati";
//		sname = "Manohar";
//		rollno = 0440;
//		qualification = "B.tech"; 
				
//	}
	
	public Student(String collegeName,String sname, int rollno, String qualification ) {
		this.collegeName = collegeName; // this keyword used here
		this.sname = sname;
		this.rollno = rollno;
		this.qualification = qualification;
		
		
	}
	
	public void displaystudentDetails() { // displaystudentDetails means Method
		System.out.println("CollegeName: " + collegeName);
		System.out.println("StudentName: " + sname);
		System.out.println("Rollno: " + rollno);
		System.out.println("Qualification: " + qualification);
// In instance method I can use this keyword		
//		this.collegeName = collegeName;
//		this.sname = sname;
//		this.rollno = rollno;
//		this.qualification = qualification;
		
	}

	public static void main(String[] args) {
//		Student s1 =new Student();
//		s1.displaystudentDetails();
		
//		Student s2 =new Student();
//		s2.displaystudentDetails();
		
		Student s1 =new Student("Pragati", "Manohar", 440, "B.tech"); // while creating the object we have to pass the values // contructor calling the parameters
		System.out.println("--------------------------------------S1----------------------------------------------");
        s1.displaystudentDetails();
		
	    Student s2 =new Student("Pragati", "Satya", 443, "B.tech"); // object collection of data contructor calling the parameters
	    System.out.println("--------------------------------------S2----------------------------------------------");
        s2.displaystudentDetails();
	    s2.sname = "SatyaRamarao";
	    System.out.println("--------------------------------------S2----------------------------------------------");
	    s2.displaystudentDetails();
	    
	    s2.collegeName = "Aditya";
	    System.out.println("--------------------------------------S2----------------------------------------------");
	    s2.displaystudentDetails();
	    System.out.println("--------------------------------------S1----------------------------------------------");
	    s1.displaystudentDetails();
	    
	 // In instance method I can not use this keyword		
//		this.collegeName = collegeName;
//		this.sname = sname;
//		this.rollno = rollno;
//		this.qualification = qualification;	    
	        

// when we are creating the object to do not waste the memory we have to identify the common data that common data we need to make it as a static your JVM will allocate the memory of the static
// we can create the n no of objects(Multiple copies)
// JVM will create only one copy
        
	}

}
