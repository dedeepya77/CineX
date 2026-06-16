package cinex.model;

import java.time.LocalDateTime;
import java.time.Duration;
import java.util.List;

public class Booking {
    
    private String bookingId;
    private String userId;
    private String multiplexName;
    private int screenNumber;
    private String movieTitle;
    private String showTime;
    private List<String> seats;
    private double totalAmount;
    private LocalDateTime bookingTime;
    private LocalDateTime movieStartTime;
    private int movieDuration;
    private String status;
    
    public Booking() {
        this.bookingId = "BK" + System.currentTimeMillis() % 100000;
        this.bookingTime = LocalDateTime.now();
        this.status = "UPCOMING";
    }
    
    public String getBookingId() { return bookingId; }
    public void setBookingId(String id) { this.bookingId = id; }
    
    public String getUserId() { return userId; }
    public void setUserId(String uid) { this.userId = uid; }
    
    public String getMultiplexName() { return multiplexName; }
    public void setMultiplexName(String n) { this.multiplexName = n; }
    
    public int getScreenNumber() { return screenNumber; }
    public void setScreenNumber(int s) { this.screenNumber = s; }
    
    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String t) { this.movieTitle = t; }
    
    public String getShowTime() { return showTime; }
    public void setShowTime(String t) { this.showTime = t; }
    
    public List<String> getSeats() { return seats; }
    public void setSeats(List<String> s) { this.seats = s; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double a) { this.totalAmount = a; }
    
    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime t) { this.bookingTime = t; }
    
    public LocalDateTime getMovieStartTime() { return movieStartTime; }
    public void setMovieStartTime(LocalDateTime t) { this.movieStartTime = t; }
    
    public int getMovieDuration() { return movieDuration; }
    public void setMovieDuration(int d) { this.movieDuration = d; }
    
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    
    public void updateStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(movieStartTime)) status = "UPCOMING";
        else if (now.isBefore(movieStartTime.plusMinutes(movieDuration))) status = "LIVE";
        else status = "COMPLETED";
    }
    
    public String getTimeUntilMovie() {
        Duration diff = Duration.between(LocalDateTime.now(), movieStartTime);
        if (diff.isNegative()) return "STARTED";
        long hours = diff.toHours();
        long mins = diff.toMinutes() % 60;
        if (hours > 0) return hours + "h " + mins + "m from now";
        if (mins > 0) return mins + " mins from now";
        return "STARTING NOW!";
    }
}