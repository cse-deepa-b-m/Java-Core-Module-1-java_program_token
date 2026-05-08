package edu.jspiders.java_core_program_module1_token;

public class Main {

	public static void main(String[] args) {
		String name="Deepa";
		int age =22;
		char sec='c';
		boolean relation=false;
		float height=5.5f;
		long phno=9876543210l;
		double sal=30000;
		int id=5;
		
		System.out.println("Name:"+name);
		System.out.println("age:"+age);
	    System.out.println("Height:"+height);
	    System.out.println("mobile-number:"+phno);
	    
	    System.out.println("section:"+sec);
	    System.out.println("IsMarried:"+relation);
	    System.out.println("-----------------------");
	    
	     name="Kavana";//re-initialization
	    System.out.println("Name:"+name);
	    
	    age+=2;//modification
	    System.out.println("age:"+age);
	    
	    System.out.println("sal:"+sal);
	    int salary=(int)sal;
	    System.out.println("salary:"+salary);
	    
	    int Section=sec;
	    System.out.println("section:"+Section);
	    System.out.println("-----------------------");
	    
	    System.out.println("incremented salary:"+ ++salary);
	    System.out.println("decremented age:"+ --age);
	    height+=15;
	    System.out.println("height changed:"+ height);
	    
	    System.out.println("BODMAS RULE OUTPUT:"+ (age+salary+name+height+relation));
	    System.out.println(!false);
	    System.out.println(~age);
	    System.out.println(id<<4);
	    System.out.println(id&age);
	    System.out.println(id^age);
	    
	    //ternary operation
	    int a=30;
	    int b=50;
	    System.out.println(a>b? "a is greater":"b is greater");
	    int c=58;
	    System.out.println(a>b?(a>c? "a is greater":"c is greater"):
	                            (b>c? "b is greater":"c is greater"));
	    
	}

}
