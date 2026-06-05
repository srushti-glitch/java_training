package oopsconcepts;


	class Employee {
	    private int empId;
	    private String name;
	    private double salary;

	    public void setEmpId(int empId) {
	        this.empId = empId;
	    }

	    public int getEmpId() {
	        return empId;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setSalary(double salary) {
	        this.salary = salary;
	    }

	    public double getSalary() {
	        return salary;
	    }
	}

	public class Encapsulation_employee {
	    public static void main(String[] args) {
	        Employee e = new Employee();

	        e.setEmpId(101);
	        e.setName("Rahul");
	        e.setSalary(50000);

	        System.out.println(e.getEmpId());
	        System.out.println(e.getName());
	        System.out.println(e.getSalary());
	    }
	}


