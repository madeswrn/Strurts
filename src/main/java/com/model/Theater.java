package com.model;

public class Theater {
    private int theater_id;
    private String name;
    private String area;
    
    public Theater(int theater_id, String name ,String area) {
    	this.setTheater_id(theater_id);
    	this.setName(name);
    	this.setArea(area);
    }

    public Theater() {
    	
    }
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public int getTheater_id() {
		return theater_id;
	}

	public void setTheater_id(int theater_id) {
		this.theater_id = theater_id;
	};
    
    
   
}
