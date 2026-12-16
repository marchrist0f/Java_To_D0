package ToDo;
import java.util.LinkedList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Task_Manager {
	
	LinkedList<Task> tasks = new LinkedList<Task>(); //Linked-List Java
	
	public void addTask(Task task) {
		
		tasks.add(task);
	}
	
	public void printTasks() {
		
		for(int i=0;i<tasks.size();i++) {
			
			System.out.println("ID: "+tasks.get(i).getID());
			System.out.println(tasks.get(i).getName());
			System.out.println(tasks.get(i).getDate());
			System.out.println(tasks.get(i).getDesc());
			System.out.println(tasks.get(i).getImportance());
			System.out.println("----------------------");
			
		}
	}
	
	
	public Task Find_ById(int id) {
		
		for(Task task : tasks) {
			
			if(task.getID()==id) {
				return task;
			}
		}
		return null;
	}
	
	
	
	
}
