package ToDo;
import java.util.Scanner;

import java.util.LinkedList;
import java.io.File;  
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;







public class Main_Program {

	public static boolean isValidDate(String input) {
		DateTimeFormatter formatter=
								DateTimeFormatter.ofPattern("d/M/uuuu")
													.withResolverStyle(ResolverStyle.STRICT);
		
		try {
			LocalDate.parse(input,formatter);
			return true;
		}catch (DateTimeParseException e) {
			return false;
		}
	}
	
	public static void DescValidation(String Desc) {
		
		int chars=Desc.length();
		
		if(Desc.length()>100) {
			System.out.println("Your Description must be until 100 Characters!");
		}else {
			System.out.println("Valid Description!");
		}
	}
	
	
	
	
	
	
	public static void main(String[] args) {
		
		
		Scanner cmd=new Scanner(System.in);
		Task_Manager manager = new Task_Manager();
		
		String Name="";
		String Date="";
		String Desc="";
		int Id=0;
		int Imp=3;
		
		
		LocalTime Current_D = LocalTime.now();  //Local Date and Time
	
		while(true) {
			
			
			System.out.println("1.Add Task");
			System.out.println("2.Modify a task");
			System.out.println("3.Display all tasks");
			
			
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
				
				System.out.println("Current Date is: " + Current_D);
				System.out.print("Add a date for your Task (Make sure is on the format D/M/Y): ");
				Date=cmd.nextLine();
				
				while(!isValidDate(Date)) {
					System.out.println("Invalid Daste Format!");
					System.out.print("Enter a valid date: ");
					Date=cmd.nextLine();
				}
				
				task.SetDate(Date);
				
				System.out.println("Write the description of your task: ");
				Desc=cmd.nextLine();
				
				DescValidation(Desc);
				
				task.SetDesc(Desc);
				
				System.out.println("Add the Importance of your task (From 1-10) :");
				Imp=cmd.nextInt();
				task.SetImp(Imp);
				
				Id+=1;
				
				System.out.println("You new task Id is: ");
				System.out.println("ID: "+task.getID());
				
				manager.addTask(task);
				
				break;
				
				
			case"2":
				
				
				System.out.println("Let's Modify a Task!");
				
				System.out.println("Which Task should we modify?");
				
				manager.printTasks();
				
				String select;
				
				System.out.println("Select the task by entering the ID: ");
				
				int selectedId=Integer.parseInt(cmd.nextLine());
				
				Task selectedTask=manager.Find_ById(selectedId);
				
				
				if(selectedTask==null) {
					System.out.println("Task not found!");
					break;
				}
				
			System.out.println("Selectd Task Is: "+selectedTask.getName());
				
			System.out.println("1. Modify Name");
			System.out.println("2. Modify Date");
		    System.out.println("3. Modify Description");
		    System.out.println("4. Modify Importance");
		    System.out.println("0. Cancel");
			
		    System.out.print("Choose: ");
		     select = cmd.nextLine();
		    
			switch(select) {
					
			case"1":
					System.out.print("Enter a new task name: ");
					String newName=cmd.nextLine();
					
					selectedTask.SetName(newName);
					
					System.out.println("Name successfully modified!");
					
					break;
			case"2":
				System.out.print("Enter a new task date: ");
				String new_Date=cmd.nextLine();
				
				selectedTask.SetDate(new_Date);
				
				while(isValidDate(new_Date)) {
					System.out.print("Please enter a valid date format!");
					
					System.out.println("Enter a valid date: ");
					new_Date=cmd.nextLine();
					
					selectedTask.SetDate(new_Date);
				}
				
				System.out.println("Date succesfully modified!");
				
				break;
				
			case"3":
				
				
				
				break;
			}
		}
			
	}
	
}

}
