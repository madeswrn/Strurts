package com.action;
import com.model.Theater;

import java.io.BufferedReader;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;

import com.dao.Theaterdao;
import com.google.gson.Gson;
import com.opensymphony.xwork2.ActionSupport;

public class TheaterListAction extends ActionSupport{
	private List<Theater> listTheater;
	private int theaterId;
	private Theater theaterr;
	
public String execute() {
	return "success";
}
public String getAllTheaters(){
	System.out.println("method execution starts   --- ");
	Theaterdao dao = new Theaterdao();
	listTheater = dao.getAllTheaters();
	if(listTheater.size()==0) return "failure";
	for(Theater x : listTheater) System.out.println(x.getName());
	return "success";
};

public String createTheater() {
    System.out.println("create theater method ----");
    HttpServletRequest request = ServletActionContext.getRequest();

    StringBuilder jsonBuilder = new StringBuilder();
    try (BufferedReader reader = request.getReader()) {
        String line;
        while ((line = reader.readLine()) != null) {
            jsonBuilder.append(line);
        }
    } catch (Exception e) {
        e.printStackTrace();
        return "failure"; // error while reading JSON
    }

    String json = jsonBuilder.toString();
    if (!json.isEmpty()) {
        Gson gson = new Gson();
        Theater theater = gson.fromJson(json, Theater.class);

        // Call DAO
        Theaterdao dao = new Theaterdao();
        boolean created = dao.addTheater(theater.getName(), theater.getArea());

        if (created) {
            System.out.println("Theater created: " + theater.getName() + " - " + theater.getArea());
           
            return "success";
        } else {
            System.out.println("Failed to create theater");
            return "failure";
        }
    }

    return "failure";
}

public String updateTheaterForm() {
    System.out.println("Fetching theater for update with ID: " + this.theaterId);
    Theaterdao dao = new Theaterdao();
    // Assume you have a new method in your DAO to get a single theater by ID
    this.theaterr = dao.getTheaterById(this.theaterId);
    System.out.println(this.theaterr.getName()+"----"+this.theaterr.getArea());
    if (this.theaterr != null) {
        return "success";
    } else {
        return "failure"; // or some other error page
    }
}

public String updateTheater() {
    System.out.println("Updating theater with ID: " + theaterr.getTheater_id());
    System.out.println("New name: " + theaterr.getName());
    System.out.println("New area: " + theaterr.getArea());

    Theaterdao dao = new Theaterdao();
    boolean updated = dao.updateTheater(this.theaterr);

    if (updated) {
        System.out.println("Theater updated successfully.");
        return "success";
    } else {
        System.out.println("Failed to update theater.");
        return "failure";
    }
}

public String deleteTheater() {
    System.out.println("Received request to delete theater with ID: " + this.theaterId);
    
    Theaterdao dao = new Theaterdao();
    boolean deleted = dao.deleteTheater(this.theaterId);
    
    if (deleted) {
        System.out.println("Theater with ID " + this.theaterId + " deleted successfully.");
        return "success";
    } else {
        System.out.println("Failed to delete theater with ID " + this.theaterId);
        return "error"; 
    }
}


public List<Theater> getListTheater(){
	return this.listTheater;
};

public void setListTheater(List<Theater> listTheater) {
	this.listTheater=listTheater;
}

public Theater getTheaterr() {
	return theaterr;
}
public void setTheaterr(Theater theaterr) {
	this.theaterr = theaterr;
}
public int getTheaterId() {
	return theaterId;
}
public void setTheaterId(int theaterId) {
	this.theaterId = theaterId;
}


}
