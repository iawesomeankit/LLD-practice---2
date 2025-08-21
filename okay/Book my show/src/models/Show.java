package models;

import java.util.Date;
import java.util.List;

public class Show {
	private int id;
	private String showName;
	private Movie movie;
	private Date startTime;
	private Date endTime;
	private Auditorium auditorium;
	private List<ShowSeat> showSeats;
}
