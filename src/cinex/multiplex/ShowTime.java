package cinex.multiplex;

import java.time.LocalTime;

public class ShowTime {
    
    private String time;
    private String label;
    private double basePrice;
    private String screenType;
    private int availableSeats;
    private int totalSeats;
    private Movie movie;
    private int hour;
    private int minute;
    
    public ShowTime(String time, String label, double price, String screenType, 
                    int available, int total) {
        this.time = time;
        this.label = label;
        this.basePrice = price;
        this.screenType = screenType;
        this.availableSeats = available;
        this.totalSeats = total;
        parseTime(time);
    }
    
    private void parseTime(String timeStr) {
        // Parse "10:15 AM" or "07:30 PM"
        String[] parts = timeStr.split("[: ]");
        hour = Integer.parseInt(parts[0]);
        minute = Integer.parseInt(parts[1]);
        String ampm = parts[2];
        if (ampm.equalsIgnoreCase("PM") && hour != 12) hour += 12;
        if (ampm.equalsIgnoreCase("AM") && hour == 12) hour = 0;
    }
    
    public String getTime() { return time; }
    public void setTime(String t) { this.time = t; parseTime(t); }
    
    public String getLabel() { return label; }
    public double getBasePrice() { return basePrice; }
    public String getScreenType() { return screenType; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int s) { this.availableSeats = s; }
    public int getTotalSeats() { return totalSeats; }
    public Movie getMovie() { return movie; }
    public void setMovie(Movie m) { this.movie = m; }
    public int getHour() { return hour; }
    public int getMinute() { return minute; }
    
    // Check if this showtime has already passed today
    public boolean isPastToday() {
        LocalTime now = LocalTime.now();
        LocalTime showTime = LocalTime.of(hour, minute);
        return now.isAfter(showTime);
    }
    
    // Check if showtime is within 30 mins (too soon to book)
    public boolean isTooSoon() {
        LocalTime now = LocalTime.now();
        LocalTime showTime = LocalTime.of(hour, minute);
        // If show has passed, it's not "too soon" - it's already past
        if (now.isAfter(showTime)) return false;
        // Calculate minutes difference
        int diffMinutes = (showTime.getHour() - now.getHour()) * 60 + 
                         (showTime.getMinute() - now.getMinute());
        return diffMinutes >= 0 && diffMinutes <= 30;
    }
    
    // Get time remaining until show starts
    public String getTimeRemaining() {
        LocalTime now = LocalTime.now();
        LocalTime showTime = LocalTime.of(hour, minute);
        int diffMinutes = (showTime.getHour() - now.getHour()) * 60 + 
                         (showTime.getMinute() - now.getMinute());
        
        if (diffMinutes < 0) return "STARTED";
        if (diffMinutes == 0) return "STARTING NOW";
        
        int hrs = diffMinutes / 60;
        int mins = diffMinutes % 60;
        if (hrs > 0) return "in " + hrs + "h " + mins + "m";
        return "in " + mins + "m";
    }
    
    public String getAvailabilityBar() {
        int barWidth = 20;
        int filled = (availableSeats * barWidth) / totalSeats;
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barWidth; i++) {
            bar.append(i < filled ? "=" : " ");
        }
        bar.append("] ").append(availableSeats).append("/").append(totalSeats);
        return bar.toString();
    }
    
    public String getStatusColor() {
        double ratio = (double) availableSeats / totalSeats;
        if (isPastToday()) return "\u001B[38;5;240m";  // Gray - Expired
        if (ratio >= 0.5) return "\u001B[32m";          // Green - Available
        if (ratio >= 0.1) return "\u001B[93m";          // Yellow - Filling Fast
        return "\u001B[31m";                              // Red - Almost Full
    }
    
    public String getStatus() {
        if (isPastToday()) return "EXPIRED";
        if (isTooSoon()) return "TOO SOON!";
        double ratio = (double) availableSeats / totalSeats;
        if (ratio >= 0.5) return "AVAILABLE";
        if (ratio >= 0.1) return "FILLING FAST!";
        return "ALMOST FULL!";
    }
    
    public boolean canBook() {
        return !isPastToday() && !isTooSoon() && availableSeats > 0;
    }
}