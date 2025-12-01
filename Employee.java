package com.vtech.set.hash;

import java.util.Objects;

public class Employee{
		
		int id;
		String name;
		
		public Employee() {
			
		}
		
		public Employee(int id, String name) {
			this.id=id;
			this.name=name;
			
			
		}
		@Override
		public int hashCode() {
			return Objects.hash(id);
			
			
		}
		@Override
		public boolean equals(Object obj) {
			if(this.name==null) {
			return true;
			}
			Employee employee=(Employee)obj;
			return this.id== employee.id && this.name.equals(employee.name);
			
			
		}

	    @Override
	    public  String toString() {
	    	return "Employee=[id="+id+",name="+name+"]";
	    }
		
		
		

	}
