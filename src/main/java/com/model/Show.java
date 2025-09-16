package com.model;

import java.sql.Date;
import java.sql.Time;

public class Show {
    private int showId;
    private Movie movie;
    private Screen screen;
    private Date showDate;    // date of show
    private Time showTime;    // time of show

    // Getters and setters
    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }

    public Screen getScreen() { return screen; }
    public void setScreen(Screen screen) { this.screen = screen; }

    public Date getShowDate() { return showDate; }
    public void setShowDate(Date showDate) { this.showDate = showDate; }

    public Time getShowTime() { return showTime; }
    public void setShowTime(Time time) { this.showTime = time; }
}
