package ToDo;
import java.util.Scanner;
import java.util.LinkedList;
import java.io.File;  
import java.io.IOException;


public class Main_Program {

	public static void main(String[] args) {
		
		String t_Name="";
		String d_t="";
		String d="";
		int id=1;
		int im=2;
		Scanner tas=new Scanner(System.in);
		Task_Manager manager = new Task_Manager();
		
		
	
		while(true) {
			
			
			System.out.println("1.Add Task");
			
			
			
			
			System.out.print("Choose: ");
			String choice = tas.nextLine();
			
			switch(choice) {
			
			case "1":
					System.out.println("You have choosen to add a task!");
					
					System.out.println("Let's Add a Task: ");
					
					t_Name=tas.nextLine();
					d_t=tas.nextLine();
					d=tas.nextLine();
					
					Task task1=new Task(t_Name,d_t,d,1,2);
						
						manager.addTask(task1);
						
						manager.printTasks();
				
			}
			
			
			
		}
	}

}
