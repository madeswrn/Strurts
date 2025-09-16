package com.action;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import java.util.Map;



import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.dao.Bookingsdao;
import com.dao.Seatdao;
import com.dao.Userdao;
import com.model.User;


public class BookTicket extends ActionSupport{
	private List<Integer> selectedSeatIds;
	private int showId;
	private String statusMessage;
	
	public String bookTickets() {
        Map<String, Object> session = ActionContext.getContext().getSession();
        User user = (User) session.get("user");

        if (user == null) {
            setStatusMessage("User not logged in.");
            return ERROR;
        }

        Bookingsdao bookingDao = new Bookingsdao();

        // Call the new transactional method in Bookingsdao
        int bookingId = bookingDao.processBookingTransaction(user.getUser_id(), showId, selectedSeatIds);

        if (bookingId > 0) {
            setStatusMessage("Booking successful!");
            return SUCCESS;
        } else {
            setStatusMessage("Booking failed. The selected seats might be unavailable.");
            return ERROR;
        }

    }
	
	public List<Integer> getSelectedSeatIds(){
		return this.selectedSeatIds;
	};
	
	public void setSelectedSeatIds(List<Integer> selectedSeatIds) {
		this.selectedSeatIds = selectedSeatIds;
	}

	public String getStatusMessage() {
		return statusMessage;
	}

	public void setStatusMessage(String statusMessage) {
		this.statusMessage = statusMessage;
	}

	public int getShowId() {
		return showId;
	}

	public void setShowId(int showId) {
		this.showId = showId;
	}
}
