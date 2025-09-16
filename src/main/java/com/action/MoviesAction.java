package com.action;

import java.util.List;

import com.dao.Moviesdao;
import com.dao.Theaterdao;
import com.model.Theater;
import com.opensymphony.xwork2.ActionSupport;
import com.model.Movie;

public class MoviesAction  extends ActionSupport{
	private List<Movie> movies;
	public String getAllMethods() {
		System.out.println("method execution starts   --- ");
		Moviesdao dao = new Moviesdao();
		movies = dao.getAllMovies();
		if(movies.size()==0) return "failure";
		for(Movie x : movies) System.out.println(x.getTitle());
		return "success";
	}
	 public List<Movie> getMovies() {
	        return movies;
	    }

	    public void setMovies(List<Movie> movies) {
	        this.movies = movies;
	    }
}
