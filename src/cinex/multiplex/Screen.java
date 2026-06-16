package cinex.multiplex;

import java.util.*;

public class Screen {
    private int screenNumber;
    private String screenType;
    private int rows;
    private int cols;
    private List<ShowTime> showtimes;
    
    public Screen(int number, String type, int rows, int cols) {
        this.screenNumber = number;
        this.screenType = type;
        this.rows = rows;
        this.cols = cols;
        this.showtimes = new ArrayList<>();
    }
    
    public int getScreenNumber() { return screenNumber; }
    public String getScreenType() { return screenType; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public List<ShowTime> getShowtimes() { return showtimes; }
    
    public void addShowtime(ShowTime st) { showtimes.add(st); }
}