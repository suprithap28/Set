package com.vtech.set.hash;

import java.util.Objects;

public class Movie {

    int yearOfRelease;
    String movieName;

    public Movie() {
    }

    public Movie(int yearOfRelease, String movieName) {
        this.yearOfRelease = yearOfRelease;
        this.movieName = movieName;
    }

    @Override
    public int hashCode() {
        return Objects.hash(yearOfRelease, movieName);
    }

    @Override
	public boolean equals(Object obj) {
		if(this.movieName==null) {
		return true;
		}
		Movie movieSet=(Movie)obj;
		return this.yearOfRelease== movieSet.yearOfRelease && this.movieName.equals(movieSet.movieName);
		
		
	}

    @Override
    public String toString() {
        return "Movie[year=" + yearOfRelease + ", name=" + movieName + "]";
    }
}
