package cinex.multiplex;

public class AMB extends Multiplex {
    
    public AMB() {
        this.name = "AMB Cinemas";
        this.location = "Kondapur";
        this.brandColor = "\u001B[38;5;208m"; // Orange
        this.emoji = "\uD83C\uDFAC";
        setupScreens();
    }
    
    @Override
    public void setupScreens() {
        Screen s1 = new Screen(1, "IMAX EXPERIENCE", 10, 13);
        s1.addShowtime(new ShowTime("09:30 AM", "Morning", 200, "IMAX", 70, 130));
        s1.addShowtime(new ShowTime("12:30 PM", "Matinee", 250, "IMAX", 50, 130));
        s1.addShowtime(new ShowTime("03:30 PM", "Evening", 300, "IMAX", 30, 130));
        s1.addShowtime(new ShowTime("06:30 PM", "Night", 350, "IMAX", 20, 130));
        s1.addShowtime(new ShowTime("09:30 PM", "Late Night", 280, "IMAX", 55, 130));
        screens.add(s1);
        
        Screen s2 = new Screen(2, "4K DIGITAL", 8, 10);
        s2.addShowtime(new ShowTime("10:30 AM", "Morning", 150, "4K", 45, 80));
        s2.addShowtime(new ShowTime("01:30 PM", "Matinee", 180, "4K", 30, 80));
        s2.addShowtime(new ShowTime("04:30 PM", "Evening", 220, "4K", 25, 80));
        s2.addShowtime(new ShowTime("07:30 PM", "Night", 250, "4K", 15, 80));
        s2.addShowtime(new ShowTime("10:30 PM", "Late Night", 200, "4K", 40, 80));
        screens.add(s2);
        
        Screen s3 = new Screen(3, "GOLD CLASS", 6, 8);
        s3.addShowtime(new ShowTime("11:00 AM", "Morning", 400, "GOLD", 30, 48));
        s3.addShowtime(new ShowTime("02:00 PM", "Matinee", 500, "GOLD", 20, 48));
        s3.addShowtime(new ShowTime("05:00 PM", "Evening", 600, "GOLD", 15, 48));
        s3.addShowtime(new ShowTime("08:00 PM", "Night", 700, "GOLD", 10, 48));
        s3.addShowtime(new ShowTime("11:00 PM", "Late Night", 500, "GOLD", 25, 48));
        screens.add(s3);
    }
}