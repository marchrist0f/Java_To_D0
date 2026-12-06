package ToDo;
import java.util.Scanner;
import java.util.LinkedList;
import java.io.File;  
import java.io.IOException;


public class Main_Program {

	public static void main(String[] args) {
		
		
		Scanner cmd=new Scanner(System.in);
		Task_Manager manager = new Task_Manager();
		
		String Name="";
		String Date="";
		String Desc="";
		int Id=1;
		int Imp=3;
		
		
	
		while(true) {
			
			
			System.out.println("1.Add Task");
			System.out.println("2.Modify a task");
			
			
			System.out.print("Choose: ");
			String choice = cmd.nextLine();
			
			switch(choice) {
			
			case "1":
				System.out.println("You have choosen to add a Task!");
				
				
				Task task=new Task(Name,Date,Desc,Id,Imp);
				
				
				System.out.print("Add a name of the Task: ");
				Name=cmd.nextLine();
				task.SetName(Name);
				System.out.println("The name that you set is: "+task.getName());
				System.out.print("Add a date for your Task: ");
				Date=cmd.nextLine();
				String[] parts = Date.split("/");
				
				int day=Integer.parseInt(parts[0]);
				int month=Integer.parseInt(parts[1]);
				int year=Integer.parseInt(parts[2]);
				
				task.SetDate(Date);
			
				while(year>=1900&&year<=1999) {
					
					System.out.println("We dont live in the 20th Century anymore!");
					System.out.print("Please add a valid Date: ");
					Date=cmd.nextLine();
				}
				
				while(year>=2026&&year<=2100) {
					System.out.println("We don't live in the future yet!");
					System.out.println("And Remember Our future is up to us!");
					
					System.out.print("Please enter a valid Date: ");
					Date=cmd.nextLine();
				}
				
				while(day<=0||month<=0 && day>=13||month>=30) {
					
					System.out.println("There are no negative months");
					System.out.print("Please enter a valid Date: ");
					Date=cmd.nextLine();
				}
				
				
			case"2":
				
				
				System.out.println("Let's Modify a Task!");
				
				System.out.println("Which Task should we modify?");
				
				
			}
			
			
			
		}
	}

}
