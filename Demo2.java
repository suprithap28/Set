package com.vtech.set.hash;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Demo2 {
	public static void main(String[] args) {
		Set<Movie> movieSet = new HashSet<Movie>();

		movieSet.add(new Movie());	
		movieSet.add(new Movie(2022, " Charlie"));
		movieSet.add(new Movie(2023, " Saaho"));
		movieSet.add(new Movie(2024, "Salaar"));
		movieSet.add(new Movie(2025, "Kantara Chapter 1"));
		movieSet.add(new Movie(2022, " Charlie"));
		movieSet.add(new Movie(2025, "Kantara Chapter 1"));
		System.out.println("HashSet: "+movieSet);
		System.out.println("===================================");
		Set<Movie> mmv = new LinkedHashSet<Movie>();
		mmv.add(new Movie());
		mmv.add(new Movie(2022, " Charlie"));
		mmv.add(new Movie(2023, " Saaho"));
		mmv.add(new Movie(2024, "Salaar"));
		mmv.add(new Movie(2025, "Kantara Chapter 1"));
		mmv.add(new Movie(2022, "Charlie"));
		mmv.add(new Movie(2025, "Kantara Chapter 1"));
		System.out.println("Linked HashSet: "+mmv);

	}

}

