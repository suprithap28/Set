package com.vtech.set.hash;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Demo1 {
	public static void main(String[] args) {
		
	    Set<Employee>employee=new HashSet<Employee>();
	    employee.add(new Employee ());
	    employee.add(new Employee());
	    employee.add(new Employee(101,"Lucky"));
	    employee.add(new Employee(102,"Salar"));
	    employee.add(new Employee(102,"varada"));
	    employee.add(new Employee(102,null));
	    employee.add(new Employee(102,"ROCKY"));
	    employee.add(new Employee(101,"Lucky"));
	    employee.add(new Employee(101,"Prabhas"));
	    System.out.println(employee);
	    
	    Set<Employee>linkedemployee=new LinkedHashSet<Employee>();
	    linkedemployee.add(new Employee ());
	    linkedemployee.add(new Employee());
	    linkedemployee.add(new Employee(101,"Lucky"));
	    linkedemployee.add(new Employee(102,"Salar"));
	    linkedemployee.add(new Employee(102,"varada"));
	    linkedemployee.add(new Employee(102,null));
	    linkedemployee.add(new Employee(102,"ROCKY"));
	    linkedemployee.add(new Employee(101,"Lucky"));
	    linkedemployee.add(new Employee(101,"Prabhas"));
	    System.out.println(linkedemployee);
	      System.out.println("=========================");
	    
	    Set<Department>department=new HashSet<Department>();
	    department.add(new Department ());
	    department.add(new Department());
	    department.add(new Department(101,"Lucky"));
	    department.add(new Department(103,"Salar"));
	    department.add(new Department(102,"varada"));
	    department.add(new Department(104,null));
	    department.add(new Department(105,"ROCKY"));
	    department.add(new Department(106,"Lucky"));
	    department.add(new Department(101,"Prabhas"));
	    System.out.println(department);
	    
	    Set<Department>linkeddepartment=new LinkedHashSet<Department>();
	    linkeddepartment.add(new Department ());
	    linkeddepartment.add(new Department());
	    linkeddepartment.add(new Department(101,"Lucky"));
	    linkeddepartment.add(new Department(102,"Salar"));
	    linkeddepartment.add(new Department(102,"varada"));
	    linkeddepartment.add(new Department(102,null));
	    linkeddepartment.add(new Department(102,"ROCKY"));
	    linkeddepartment.add(new Department(101,"Lucky"));
	    linkeddepartment.add(new Department(101,"Prabhas"));
	    System.out.println(linkeddepartment);
	}
}


	    
			
