package cinex.multiplex;

public class PVR extends Multiplex {
    
    public PVR() {
        this.name = "PVR Cinemas";
        this.location = "Gachibowli";
        this.brandColor = "\u001B[38;5;196m"; // Red
        this.emoji = "\uD83C\uDFAC";
        setupScreens();
    }
    
    @Override
    public void setupScreens() {
        Screen s1 = new Screen(1, "BARCO FLAGSHIP", 10, 13);
        s1.addShowtime(new ShowTime("10:15 AM", "Morning", 150, "BARCO FLAGSHIP", 85, 130));
        s1.addShowtime(new ShowTime("01:30 PM", "Matinee", 180, "BARCO FLAGSHIP", 60, 130));
        s1.addShowtime(new ShowTime("04:45 PM", "Evening", 220, "BARCO FLAGSHIP", 40, 130));
        s1.addShowtime(new ShowTime("07:30 PM", "Night", 250, "BARCO FLAGSHIP", 25, 130));
        s1.addShowtime(new ShowTime("10:00 PM", "Late Night", 200, "BARCO FLAGSHIP", 70, 130));
        screens.add(s1);
        
        Screen s2 = new Screen(2, "LASER DOLBY ATMOS", 8, 10);
        s2.addShowtime(new ShowTime("10:00 AM", "Morning", 250, "LASER DOLBY", 50, 80));
        s2.addShowtime(new ShowTime("01:00 PM", "Matinee", 300, "LASER DOLBY", 35, 80));
        s2.addShowtime(new ShowTime("04:00 PM", "Evening", 350, "LASER DOLBY", 20, 80));
        s2.addShowtime(new ShowTime("07:00 PM", "Night", 400, "LASER DOLBY", 15, 80));
        s2.addShowtime(new ShowTime("10:00 PM", "Late Night", 300, "LASER DOLBY", 45, 80));
        screens.add(s2);
        
        Screen s3 = new Screen(3, "HDR BY BARCO", 12, 15);
        s3.addShowtime(new ShowTime("11:00 AM", "Morning", 120, "HDR", 120, 180));
        s3.addShowtime(new ShowTime("02:00 PM", "Matinee", 150, "HDR", 90, 180));
        s3.addShowtime(new ShowTime("05:00 PM", "Evening", 180, "HDR", 60, 180));
        s3.addShowtime(new ShowTime("08:00 PM", "Night", 200, "HDR", 40, 180));
        s3.addShowtime(new ShowTime("11:00 PM", "Late Night", 150, "HDR", 100, 180));
        screens.add(s3);
    }
}