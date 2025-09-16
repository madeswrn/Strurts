package com.action;

import com.opensymphony.xwork2.ActionSupport;
import com.dao.Screendao;

import com.model.Screen;

import java.util.List;


public class ScreenAction extends ActionSupport {
	
    private int theaterId;
    private Screen screen;
    private List<Screen> screens;
    private String theaterName; // Add this to display on the screen list page

    public String listScreens() {
        Screendao dao = new Screendao();
        this.screens = dao.getScreensByTheater(this.theaterId);
        // You might also want to get the theater name to display on the next page
        // You would need a Theaterdao method for this
         this.theaterName = screens.get(0).getTheater().getName();
        return "success";
    }

    public String addScreenMethod() {
        try {
         
            if (this.screen == null) {
                addActionError("Screen data is missing or could not be parsed. Ensure the JSON payload and Content-Type header are correct.");
                return ERROR;
            }
            if (this.theaterId <= 0) {
                addActionError("Invalid Theater ID.");
                return ERROR;
            }

            Screendao dao = new Screendao();
            boolean success = dao.addScreen(this.screen, this.theaterId);

            if (success) {
                addActionMessage("Screen added successfully!");
                return SUCCESS;
            } else {
                addActionError("Failed to add the screen to the database.");
                return ERROR;
            }

        } catch (Exception e) {
            e.printStackTrace();
            addActionError("An error occurred while adding the screen: " + e.getMessage());
            return ERROR;
        }
    }
    // Getters and setters for Struts to populate properties from the form
    public int getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(int theaterId) {
        this.theaterId = theaterId;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public void setScreens(List<Screen> screens) {
        this.screens = screens;
    }

    public String getTheaterName() {
        return theaterName;
    }

    public void setTheaterName(String theaterName) {
        this.theaterName = theaterName;
    }

	public Screen getScreen() {
		return screen;
	}

	public void setScreen(Screen screen) {
		this.screen = screen;
	}
}