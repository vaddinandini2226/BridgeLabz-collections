package employee;

public class EmployeeUC7 {

//	Static  Variables or Class Members
	final static int WAGE_PER_DAY=20;
	final static  int WORKING_HOURS=8;
	
//	class Methods      
	
	static int  calculateWage()
	{
		return WAGE_PER_DAY*WORKING_HOURS;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Day wage: "+calculateWage());
	}
 
}
