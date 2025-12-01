package com.vtech.set.hash;
import java.util.Objects;

public class Department {
	
			
			int id;
			String name;
			
			public Department() {
				
			}
			
			public Department(int id, String name) {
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
				Department department=(Department)obj;
				return this.id== department.id && this.name.equals(department.name);
				
				
			}

		    @Override
		    public  String toString() {
		    	return "Department=[id="+id+",name="+name+"]";
		    }
			
			
			

		}


	