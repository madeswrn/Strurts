package com.action;

import com.dao.Seatdao;
import com.model.Seat;
import com.opensymphony.xwork2.ActionSupport;

import java.util.List;



public class BookAction extends ActionSupport{
	private int ShowId;
	private int screenId;
	private List<Integer> bookedSeats ;
	private List<Seat> seats;
	
	public String getAllseats() {
		Seatdao  seatdao = new Seatdao();
		seats = seatdao.getAllSeatsByScreenId(screenId);
		if(seats==null) return "failure";
		for(Seat x : seats) System.out.println(x.getSeatId() +"--"+x.getSeatNumber());
		return "success";
	}
	
	public String getAllBookedSeats() {
		Seatdao seatdao = new Seatdao();
		bookedSeats = seatdao.getAllBookedSeatsByShowId(ShowId);
		if(bookedSeats==null) return "failure";
		for(int x : bookedSeats) System.out.print(x+" ");
		return "success";
	}
	
	public String BookaShow() {
		return "success";
	}
	public int getShowId() {
		return ShowId;
	}


	public void setShowId(int showId) {
		ShowId = showId;
	}


	public int getScreenId() {
		return screenId;
	}


	public void setScreenId(int screenId) {
		this.screenId = screenId;
	}





	public List<Integer> getBookedSeats() {
		return bookedSeats;
	}





	public void setBookedSeats(List<Integer> bookedSeats) {
		this.bookedSeats = bookedSeats;
	}
	
	public List<Seat> getSeats(){
		return this.seats;
	}
	
	public void setSeats(List<Seat> seats) {
		this.seats= seats;
	}

	
}
