package com.action;

import com.opensymphony.xwork2.ActionSupport;
import com.model.Theater;

import java.util.List;

import com.dao.Theaterdao;


public class TheatersAction extends ActionSupport{
	private int movieId;
	private List<Theater> theaters;
	
	public String execute() {
		System.out.println(getMovieId());
		return "success";
	}
	public String getTheaterByMovId() {
		Theaterdao dao = new Theaterdao();
		theaters = dao.getAllheatersByMovieId(movieId);
		if(theaters==null) return "failure";
		for(Theater x : theaters) System.out.println(x.getName());
		return "success";
	}
	
	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}
	public List<Theater> getTheaters() {
		return theaters;
	}
	public void setTheaters(List<Theater> theaters) {
		this.theaters = theaters;
	}
}
