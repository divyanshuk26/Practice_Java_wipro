package stringOperations;

public class employer {
	public class EmployeeReport {
	    public static void main(String[] args) {
	        StringBuffer report = new StringBuffer();
	        report.append("Employee Profile \n");
	        report.append("Name: \n");
	        report.append("ID: EMP123\n");
	        report.append("Department: Testing\n");
	        report.append("Salary: ₹45,000\n");
	        report.append("----------------------------\n");
	        System.out.println(report);
	    }
	}
}
