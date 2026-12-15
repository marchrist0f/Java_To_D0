package ToDo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task{
	
	String Task_Name="";
	String Task_Date="";
	int Task_Id;
	
	String Task_Desc="";
	
	int Task_Importance;
	
		public Task(String Name,String Date,String Desc,int Id,int Importance) {
			
			this.Task_Name=Name;
			this.Task_Date=Date;
			this.Task_Desc=Desc;
			this.Task_Id=Id;
			this.Task_Importance=Importance;
			
			
		}
		
		public String getName() {
			
			return this.Task_Name;
		}
		
		public String getDate() {
			return this.Task_Date;
		}
		
		public String getDesc() {
			return this.Task_Desc;
		}
		
		public int getImportance() {
			return this.Task_Importance;
		}
		
		public int getID() {
			return this.Task_Id;
		}
		
		
		public void SetName(String Name) {
			this.Task_Name=Name;
		}
		
		public void SetDate(String Date) {
			this.Task_Date=Date;
		}
		
		public void SetDesc(String Desc) {
			this.Task_Desc=Desc;
		}
		
		public void SetImp(int Importance) {
			this.Task_Importance=Importance;
		}
		
		
		
}
