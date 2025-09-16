package com.action;

import java.util.List;

import com.dao.Showsdao;
import com.model.Show;
import com.opensymphony.xwork2.ActionSupport;


public class ShowsAction extends ActionSupport{
	private int movieId;
	private int TheaterId;
	private List<Show> shows;
	
	public String getShowsByMovieIdTheaterId() {
		Showsdao dao = new Showsdao();
		shows = dao.getShowsByMovIdAndTheaterId(movieId, TheaterId);
		if(shows==null) return "failure";
		for(Show x : shows) System.out.println(x.getScreen().getName());
		return "success";
	}

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public int getTheaterId() {
		return TheaterId;
	}

	public void setTheaterId(int theaterId) {
		TheaterId = theaterId;
	}

	public List<Show> getShows() {
		return shows;
	}

	public void setShows(List<Show> shows) {
		this.shows = shows;
	}

}
