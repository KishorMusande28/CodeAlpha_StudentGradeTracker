import java.util.Scanner;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		
		
		
	Scanner sc = new Scanner(System.in);
	ArrayList<Student> students = new ArrayList<>();
	boolean running = true; 
	while (running) {
		
		System.out.println("===== STUDENT GRADE TRACKER ===== ");
		System.out.println(" 1. Add Student");
		System.out.println(" 2. View Report");
		System.out.println(" 3. Exit");
		System.out.println(" 4. Search Student");
		System.out.println(" 5. Delete Student");
		System.out.println("----------*----------*----------*----------");
		System.out.print("Choose: ");
	
		
		int choice = sc.nextInt();
		
	
		switch (choice) {
		
		case 1 :  sc.nextLine();                         
	    System.out.print("Name: ");
	    String name = sc.nextLine() ;           

	    System.out.print("Roll: ");
	    int roll = sc.nextInt();            

	    int[] m = new int[5];
	    for (int i = 0; i < 5; i++) {
	        System.out.print("Marks of subject " + (i + 1) + ": ");
	        m[i] = sc.nextInt();          
	    }

	    students.add(new Student(name,roll, m));               
	    System.out.println("Student added!");
	    
	    System.out.println("-------------------------------------------------------");
	    
	    break;
	    
		case 2 :
			
			if (students.isEmpty()) {
			    System.out.println("No students found!");
			} else {
			    
			}

		    for (int i = 0; i < students.size(); i++) {

		        Student s = students.get(i);

		        System.out.println("Name: " + s.getName());
		        System.out.println("Roll: " + s.getRollNum());
		        System.out.println("Average: " + s.getAverage());
		        System.out.println("Highest: " + s.getHighest());
		        System.out.println("Lowest: " + s.getLowest());
		        System.out.println("Grade: " + s.getGrade());
		        System.out.println("---------------------------------------------------");

		    }

		    break;
		    
		case 3 : System.out.println(" Exit "); running = false; break;
		
		case 4:
		
		    System.out.print("Enter Roll Number: ");
		    int searchRoll = sc.nextInt();
              
		    boolean found = false;
		    
		    for (int i = 0; i < students.size(); i++) {
		        Student s = students.get(i);

		        if (s.getRollNum() == searchRoll) {
		        	
		        	 found = true;
		            System.out.println("Student Found!");
		            System.out.println("Name: " + s.getName());
		            System.out.println("Roll: " + s.getRollNum());
		            System.out.println("Average: " + s.getAverage());
		            System.out.println("Grade: " + s.getGrade());
		            
		           
		           
		        }
		        
		        }
		    if (found == false) {
	            System.out.println("Student Not Found!");
		    }
		    break;
		    
		case 5: {
			
			 

		    System.out.print("Enter Roll Number: ");
		    int deletRoll = sc.nextInt();
		    
		    boolean deletfound = false;

		    for (int i = 0; i < students.size(); i++) {
		        Student s = students.get(i);

		        if (s.getRollNum() == deletRoll) {
		            students.remove(i);
		            deletfound = true;
		            System.out.println("Student Deleted!");
		            break;
		        }
		    }

		    if (deletfound == false) {
		        System.out.println("Student Not Found!");
		    }
		    break;
		}
		    
		
		
		default : System.out.println("Invalid choice, parat try kar."); break;
			
			
		}
		
		
	}
	
	sc.close();
		

	}

}

