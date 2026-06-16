package cinex.multiplex;

public class MovieMax extends Multiplex {
    
    public MovieMax() {
        this.name = "Movie Max";
        this.location = "Hitech City";
        this.brandColor = "\u001B[38;5;129m"; // Purple
        this.emoji = "\uD83C\uDFAC";
        setupScreens();
    }
    
    @Override
    public void setupScreens() {
        Screen s1 = new Screen(1, "MEGASCREEN", 12, 15);
        s1.addShowtime(new ShowTime("10:00 AM", "Morning", 180, "MEGASCREEN", 100, 180));
        s1.addShowtime(new ShowTime("01:00 PM", "Matinee", 220, "MEGASCREEN", 80, 180));
        s1.addShowtime(new ShowTime("04:00 PM", "Evening", 260, "MEGASCREEN", 50, 180));
        s1.addShowtime(new ShowTime("07:00 PM", "Night", 300, "MEGASCREEN", 30, 180));
        s1.addShowtime(new ShowTime("10:00 PM", "Late Night", 240, "MEGASCREEN", 60, 180));
        screens.add(s1);
        
        Screen s2 = new Screen(2, "DOLBY 7.1", 10, 13);
        s2.addShowtime(new ShowTime("09:00 AM", "Morning", 160, "DOLBY 7.1", 65, 130));
        s2.addShowtime(new ShowTime("12:00 PM", "Matinee", 200, "DOLBY 7.1", 45, 130));
        s2.addShowtime(new ShowTime("03:00 PM", "Evening", 240, "DOLBY 7.1", 35, 130));
        s2.addShowtime(new ShowTime("06:00 PM", "Night", 280, "DOLBY 7.1", 20, 130));
        s2.addShowtime(new ShowTime("09:00 PM", "Late Night", 220, "DOLBY 7.1", 50, 130));
        screens.add(s2);
    }
}