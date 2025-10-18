package oops.org;

public class encap_2 {
	
	private String name;
	private int id;
	private Double salary;
	private String add;
	
	public  String getname() {
		return name;
		
	}
	
	public void setname(String newname) {
		this.name = newname;
	}
	
	public int getid() {
		return id;
	}
	
	public void setid(int newid) {
		this.id = newid;
	}
	
	public Double getsalary() {
		return salary;
	}
	
	public void setsalary(Double newsal) {
		this.salary=newsal;
	}
	
	public void setadd(String add) {
		this.add = add;
	}
	public String getadd() {
		return add;
	}
	
	public static void main(String[] args) {
		encap_2 ec = new encap_2();
		ec.setname("raj");
		ec.setid(235);
		ec.setsalary(100000.0);
		ec.setadd("Chennai");
		System.out.println("emp address: "+ec.getadd());
		System.out.println("employee name : " + ec.getname());
		System.out.println("employee id : " + ec.getid());
		System.out.println("employee salary : " + ec.getsalary());

		
	}
	
	
		
	}


