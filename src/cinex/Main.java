package cinex;

import cinex.data.DataStore;
import cinex.model.*;
import cinex.service.*;
import cinex.ui.*;
import cinex.multiplex.*;
import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    
    private static User currentUser = null;
    private static Multiplex[] cinemas;
    private static Movie[] allMovies;
    
    static {
        cinemas = new Multiplex[]{new PVR(), new AMB(), new MovieMax()};
        allMovies = Movie.getAllMovies();
    }
    
    public static void main(String[] args) {
        showSplashScreen();
        while (true) {
            while (currentUser == null) currentUser = AuthService.showAuthMenu();
            boolean running = true;
            while (running) {
                int choice = showMainMenu();
                switch (choice) {
                    case 1: handleMovieSelection(); break;
                    case 2: showMyBookings(); break;
                    case 3: showProfile(); break;
                    case 4: logout(); running = false;
                        if (currentUser == null) {
                            UIHelper.clearScreen();
                            System.out.println();
                            System.out.println(UIHelper.centerLine(BrandColors.CYAN + "Logged out successfully!" + BrandColors.RESET));
                            UIHelper.sleep(1500);
                        }
                        break;
                }
            }
        }
    }
    
    // ==================== SPLASH ====================
    
    private static void showSplashScreen() {
        UIHelper.clearScreen();
        UIHelper.hideCursor();
        
        String[] art = {
            "______         ______        __    __        ________        __    __ ",
            " /      \\       /      |      /  \\  /  |      /        |      /  |  /  |",
            "/$$$$$$  |      $$$$$$/       $$  \\ $$ |      $$$$$$$$/       $$ |  $$ |",
            "$$ |  $$/         $$ |        $$$  \\$$ |      $$ |__          $$  \\/$$/ ",
            "$$ |              $$ |        $$$$  $$ |      $$    |          $$  $$<  ",
            "$$ |   __         $$ |        $$ $$ $$ |      $$$$$/            $$$$  \\ ",
            "$$ \\__/  |       _$$ |_       $$ |$$$$ |      $$ |_____        $$ /$$  |",
            "$$    $$/       / $$   |      $$ | $$$ |      $$       |      $$ |  $$ |",
            " $$$$$$/        $$$$$$/       $$/   $$/       $$$$$$$$/       $$/   $$/ ",
            "",
            "YOUR PREMIUM CINEMA EXPERIENCE",
            "",
        };
        
        String[] glowSeq = {"\u001B[38;5;220m","\u001B[38;5;222m","\u001B[38;5;224m","\u001B[38;5;226m","\u001B[38;5;227m"};
        
        // Find max line length for centering
        int maxLen = 0;
        for (String line : art) if (line.length() > maxLen) maxLen = line.length();
        
        for (int g = 0; g < glowSeq.length; g++) {
            if (g > 0) System.out.print("\033[H");
            System.out.println();
            for (String line : art) {
                System.out.println(UIHelper.centerLine(glowSeq[g] + BrandColors.BOLD + line + BrandColors.RESET));
            }
            UIHelper.sleep(200);
        }
        UIHelper.sleep(800);
        for (int g = glowSeq.length-1; g >= 0; g--) {
            System.out.print("\033[H");
            System.out.println();
            for (String line : art) {
                System.out.println(UIHelper.centerLine(glowSeq[g] + BrandColors.BOLD + line + BrandColors.RESET));
            }
            UIHelper.sleep(150);
        }
        
        UIHelper.clearScreen();
        System.out.println(); System.out.println();
        System.out.println(UIHelper.centerLine(BrandColors.CINEX_GOLD + "Loading CineX..." + BrandColors.RESET));
        System.out.println();
        loadingBar(2000);
        UIHelper.showCursor();
    }
    
    private static void loadingBar(int ms) {
        int steps = 20, bw = 40;
        for (int i = 0; i <= steps; i++) {
            int pct = (i*100)/steps, filled = (pct*bw)/100;
            StringBuilder bar = new StringBuilder("[");
            for (int j = 0; j < bw; j++) bar.append(j < filled ? "\u2588" : "\u2591");
            bar.append("] ").append(pct).append("%");
            System.out.print("\r" + UIHelper.centerLine(BrandColors.YELLOW + bar.toString() + BrandColors.RESET));
            UIHelper.sleep(ms/steps);
        }
        System.out.println("\n");
    }
    
    // ==================== CLOCK ====================
    
    private static void showClock() {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy  |  hh:mm:ss a"));
        System.out.println(UIHelper.centerLine(BrandColors.CYAN + BrandColors.BOLD + "  " + EmojiConstants.CLOCK + "  " + now + "  " + BrandColors.RESET));
        System.out.println();
    }
    
    // ==================== MAIN MENU ====================
    
    private static int showMainMenu() {
        UIHelper.clearScreen();
        showClock();
        UIHelper.printHeader("C I N E X", EmojiConstants.CINEMA, BrandColors.CINEX_GOLD);
        printUserInfo();
        System.out.println();
        String[] opts = {"Book Movie Tickets", "My Bookings", "My Profile", "Logout"};
        UIHelper.printMenuOptions(opts);
        UIHelper.printSeparator(BrandColors.CINEX_GOLD);
        return UIHelper.getIntInput("Select option", 1, 4);
    }
    
    private static void printUserInfo() {
        int pts = currentUser.getLoyaltyPoints();
        String left = "  " + currentUser.getFullName();
        String center = "Loyalty Points: " + pts + " pts";
        String right = "Spent: Rs." + String.format("%.2f", currentUser.getTotalSpent()) + "  ";
        
        int w = UIHelper.CONSOLE_WIDTH / 3;
        String l = String.format("%-" + w + "s", left);
        String c = UIHelper.centerInBox(center, w);
        String r = String.format("%" + w + "s", right);
        
        String sep = BrandColors.CINEX_GOLD + UIHelper.repeatChar('-', UIHelper.CONSOLE_WIDTH) + BrandColors.RESET;
        System.out.println(sep);
        System.out.println(BrandColors.CYAN + l + c + r + BrandColors.RESET);
        System.out.println(sep);
    }
    
    // ==================== MOVIE SELECTION ====================
    
    private static void handleMovieSelection() {
        UIHelper.clearScreen();
        showClock();
        UIHelper.printHeader("NOW SHOWING", EmojiConstants.CINEMA, BrandColors.CINEX_GOLD);
        System.out.println();
        
        for (int i = 0; i < allMovies.length; i++) {
            Movie m = allMovies[i];
            String num = "  [" + (i+1) + "]";
            String title = String.format("%-35s", truncate(m.getTitle(), 35));
            String stars = String.format("%-5s", m.getStarRating());
            String rating = String.format("%.1f/5", m.getImdbRating());
            String cert = String.format("%-3s", m.getCertification());
            String dur = String.format("%d mins", m.getDuration());
            String lang = String.format("%-8s", m.getLanguage());
            String d3 = m.is3D() ? " [3D]" : "";
            System.out.println(UIHelper.centerLine(num + "  " + title + " " + stars + " " + rating + " " + cert + " " + dur + " " + lang + d3));
        }
        System.out.println(UIHelper.centerLine("  [" + (allMovies.length+1) + "]  Back to Main Menu"));
        System.out.println();
        
        int mc = UIHelper.getIntInput("Select movie", 1, allMovies.length+1);
        if (mc == allMovies.length+1) return;
        
        Movie selectedMovie = allMovies[mc-1];
        
        UIHelper.clearScreen();
        showClock();
        UIHelper.printHeader(selectedMovie.getTitle(), EmojiConstants.CINEMA, BrandColors.CINEX_GOLD);
        System.out.println();
        String[] dateOpts = {"Today", "Tomorrow", "Day After Tomorrow"};
        UIHelper.printMenuOptions(dateOpts);
        int dc = UIHelper.getIntInput("Select date", 1, 3);
        int daysAhead = dc-1;
        LocalDate selectedDate = LocalDate.now().plusDays(daysAhead);
        
        UIHelper.clearScreen();
        showClock();
        UIHelper.printHeader(selectedMovie.getTitle(), EmojiConstants.CINEMA, BrandColors.CINEX_GOLD);
        System.out.println();
        System.out.println(UIHelper.centerLine("    " + EmojiConstants.CALENDAR + " " + selectedDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))));
        System.out.println();
        System.out.println("    Available at:");
        System.out.println();
        
        List<CinemaScreen> available = new ArrayList<>();
        String currentCinema = "";
        int counter = 0;
        
        for (Multiplex cinema : cinemas) {
            for (Screen screen : cinema.getScreens()) {
                ShowTime firstAvail = null;
                for (ShowTime st : screen.getShowtimes()) {
                    st.setMovie(selectedMovie);
                    if (daysAhead == 0) {
                        if (!st.isPastToday() && !st.isTooSoon() && st.getAvailableSeats() > 0) {
                            firstAvail = st; break;
                        }
                    } else {
                        firstAvail = st; break;
                    }
                }
                if (firstAvail != null) {
                    available.add(new CinemaScreen(cinema, screen, firstAvail));
                    if (!cinema.getName().equals(currentCinema)) {
                        currentCinema = cinema.getName();
                        if (counter > 0) System.out.println();
                        System.out.println(UIHelper.centerLine("    " + cinema.getBrandColor() + BrandColors.BOLD + 
                            cinema.getEmoji() + " " + cinema.getName() + " - " + cinema.getLocation() + BrandColors.RESET));
                    }
                    counter++;
                    ShowTime st = firstAvail;
                    System.out.println(UIHelper.centerLine(String.format("        %-2d. %-20s  |  Next: %-8s  |  Rs.%-4.0f",
                        counter, screen.getScreenType(), st.getTime(), st.getBasePrice())));
                }
            }
        }
        
        if (available.isEmpty()) {
            UIHelper.showWarning("No shows available!");
            UIHelper.pressEnterToContinue();
            return;
        }
        
        System.out.println();
        System.out.println(UIHelper.centerLine("    [" + (available.size()+1) + "]  Back"));
        System.out.println();
        
        int sc = UIHelper.getIntInput("Select cinema/screen", 1, available.size()+1);
        if (sc == available.size()+1) return;
        
        CinemaScreen selected = available.get(sc-1);
        showShowtimeSelection(selected.cinema, selected.screen, selectedMovie, selectedDate, daysAhead);
    }
    
    private static void showShowtimeSelection(Multiplex cinema, Screen screen, Movie movie, LocalDate date, int daysAhead) {
        UIHelper.clearScreen();
        showClock();
        UIHelper.printHeader(cinema.getName() + " - " + screen.getScreenType(), EmojiConstants.CINEMA, cinema.getBrandColor());
        
        System.out.println(UIHelper.centerLine("    " + EmojiConstants.CINEMA + " " + movie.getTitle()));
        System.out.println(UIHelper.centerLine("    " + movie.getStarRating() + " " + movie.getImdbRating() + "/5 | " + 
            movie.getCertification() + " | " + movie.getDuration() + " mins | " + movie.getLanguage() + (movie.is3D() ? " [3D]" : "")));
        System.out.println(UIHelper.centerLine("    " + EmojiConstants.CALENDAR + " " + date.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))));
        System.out.println();
        
        List<ShowTime> sts = screen.getShowtimes();
        List<ShowTime> avail = new ArrayList<>();
        for (ShowTime st : sts) {
            st.setMovie(movie);
            if (daysAhead == 0) {
                if (!st.isPastToday() && !st.isTooSoon() && st.getAvailableSeats() > 0) avail.add(st);
            } else avail.add(st);
        }
        
        if (avail.isEmpty()) { UIHelper.showWarning("No shows available!"); UIHelper.pressEnterToContinue(); return; }
        
        String[] opts = new String[avail.size()+1];
        for (int i = 0; i < avail.size(); i++) {
            ShowTime st = avail.get(i);
            opts[i] = String.format("%-10s %-10s Rs.%-4.0f %s%s %s%s",
                st.getTime(), st.getLabel(), st.getBasePrice(),
                st.getStatusColor(), st.getStatus() + BrandColors.RESET, st.getAvailabilityBar(),
                daysAhead == 0 ? " " + st.getTimeRemaining() : "");
        }
        opts[avail.size()] = "Back";
        UIHelper.printMenuOptions(opts);
        
        int stc = UIHelper.getIntInput("Select showtime", 1, opts.length);
        if (stc == opts.length) return;
        
        ShowTime selSt = avail.get(stc-1);
        int maxS = Math.min(10, selSt.getAvailableSeats());
        int tickets = UIHelper.getIntInput("How many seats?", 1, maxS);
        
        String bookingKey = cinema.getName() + "-" + screen.getScreenNumber() + "-" + selSt.getTime();
        List<String> alreadyBooked = DataStore.getInstance().getBookedSeats(bookingKey);
        SeatLayout layout = new SeatLayout(screen.getRows(), screen.getCols(), alreadyBooked);
        layout.interactiveSelect(tickets);
        if (layout.getSelectedSeats().isEmpty()) return;
        
        // Loyalty Points
        double loyaltyDiscount = 0;
        int pointsToRedeem = 0;
        int availablePoints = currentUser.getLoyaltyPoints();
        
        if (availablePoints >= 10) {
            UIHelper.clearScreen();
            showClock();
            System.out.println();
            System.out.println(UIHelper.centerLine(BrandColors.CINEX_GOLD + BrandColors.BOLD + "LOYALTY REWARDS" + BrandColors.RESET));
            System.out.println();
            System.out.println(UIHelper.centerLine("Available Points: " + BrandColors.YELLOW + availablePoints + " pts" + BrandColors.RESET));
            System.out.println();
            
            List<String> pointOpts = new ArrayList<>();
            if (availablePoints >= 50) pointOpts.add("Redeem 50 pts = Rs.300 OFF");
            if (availablePoints >= 20) pointOpts.add("Redeem 20 pts = Rs.100 OFF");
            if (availablePoints >= 10) pointOpts.add("Redeem 10 pts = Rs.50 OFF");
            pointOpts.add("Skip - Don't redeem");
            
            UIHelper.printMenuOptions(pointOpts.toArray(new String[0]));
            int ptChoice = UIHelper.getIntInput("Select option", 1, pointOpts.size());
            
            if (ptChoice < pointOpts.size()) {
                String chosen = pointOpts.get(ptChoice - 1);
                if (chosen.contains("50 pts")) { loyaltyDiscount = 300; pointsToRedeem = 50; }
                else if (chosen.contains("20 pts")) { loyaltyDiscount = 100; pointsToRedeem = 20; }
                else if (chosen.contains("10 pts")) { loyaltyDiscount = 50; pointsToRedeem = 10; }
                UIHelper.showSuccess("Redeemed " + pointsToRedeem + " points! Save Rs." + (int)loyaltyDiscount + "!");
            }
        }
        
        // Food
        CinemaFoodCounter food = new CinemaFoodCounter();
        UIHelper.clearScreen();
        showClock();
        System.out.println();
        System.out.println(UIHelper.centerLine(BrandColors.CYAN + "+" + UIHelper.repeatChar('-', 60) + "+" + BrandColors.RESET));
        System.out.println(UIHelper.centerLine(BrandColors.CYAN + "|" + BrandColors.RESET + 
            UIHelper.centerInBox("PRE-BOOK SNACKS?", 60) + BrandColors.CYAN + "|" + BrandColors.RESET));
        System.out.println(UIHelper.centerLine(BrandColors.CYAN + "+" + UIHelper.repeatChar('-', 60) + "+" + BrandColors.RESET));
        System.out.println();
        System.out.println(UIHelper.centerLine(BrandColors.GREEN_BRIGHT + "[1] Yes - Browse Food Menu (Save 10%!)" + BrandColors.RESET));
        System.out.println(UIHelper.centerLine(BrandColors.RED_BRIGHT + "[2] No - Skip to Payment" + BrandColors.RESET));
        
        Scanner fsc = new Scanner(System.in);
        System.out.println();
        System.out.print(UIHelper.centerLine("Enter choice (1 or 2): "));
        int fch = fsc.nextInt(); fsc.nextLine();
        if (fch == 1) food.interactiveOrder();
        
        // Billing
        double ticketTotal = layout.getTotalPrice();
        double foodTotal = food.getTotal();
        double fd = foodTotal > 0 ? foodTotal * 0.10 : 0;
        double billSubtotal = Math.max(0, ticketTotal + foodTotal - fd - loyaltyDiscount);
        
        Bill bill = BillingEngine.calculate(billSubtotal);
        
        UIHelper.clearScreen();
        showClock();
        UIHelper.printBox("BOOKING SUMMARY", buildReceipt(cinema.getName(), screen, movie, selSt, 
            layout, food, bill, fd, loyaltyDiscount, pointsToRedeem), BrandColors.CINEX_GOLD);
        
        if (PaymentGateway.process(bill.getFinalAmount(), "MULTIPLEX", currentUser)) {
            if (pointsToRedeem > 0) currentUser.redeemLoyaltyPoints(pointsToRedeem);
            int earned = (int)(bill.getFinalAmount() / 100);
            currentUser.addLoyaltyPoints(earned);
            DataStore.getInstance().bookSeats(bookingKey, layout.getSelectedSeats());
            
            Booking booking = new Booking();
            booking.setUserId(currentUser.getUserId());
            booking.setMultiplexName(cinema.getName());
            booking.setScreenNumber(screen.getScreenNumber());
            booking.setMovieTitle(movie.getTitle());
            booking.setShowTime(selSt.getTime());
            booking.setSeats(layout.getSelectedSeats());
            booking.setTotalAmount(bill.getFinalAmount());
            booking.setMovieStartTime(LocalDateTime.of(date, LocalTime.of(selSt.getHour(), selSt.getMinute())));
            booking.setMovieDuration(movie.getDuration());
            DataStore.getInstance().addBooking(booking);
            UIHelper.showSuccess("Booking Confirmed! Earned " + earned + " points!");
        }
        UIHelper.pressEnterToContinue();
    }
    
    private static String[] buildReceipt(String cinema, Screen screen, Movie movie, ShowTime st,
                                         SeatLayout layout, CinemaFoodCounter food, Bill bill, 
                                         double fd, double loyaltyDisc, int ptsRedeemed) {
        List<String> lines = new ArrayList<>();
        lines.add(EmojiConstants.CINEMA + " " + movie.getTitle());
        lines.add("Cinema: " + cinema + " | " + screen.getScreenType());
        lines.add("Time: " + st.getTime());
        lines.add("");
        lines.add("-- TICKETS --");
        lines.add("Seats: " + String.join(", ", layout.getSelectedSeats()));
        lines.add("Tickets: Rs." + (int)layout.getTotalPrice());
        if (!food.isEmpty()) {
            lines.add("");
            lines.add("-- FOOD --");
            for (String fl : food.getReceiptLines()) lines.add(fl);
            lines.add("Food Discount (10%): -Rs." + (int)fd);
        }
        if (loyaltyDisc > 0) {
            lines.add("");
            lines.add("-- LOYALTY POINTS --");
            lines.add("Redeemed " + ptsRedeemed + " pts = -Rs." + (int)loyaltyDisc);
        }
        lines.add("");
        lines.add("Subtotal: Rs." + (int)bill.getSubtotal());
        if (bill.getDiscount() > 0) lines.add("Discount: -Rs." + (int)bill.getDiscount());
        lines.add("GST: Rs." + (int)bill.getGst());
        lines.add("TOTAL: Rs." + (int)bill.getFinalAmount());
        return lines.toArray(new String[0]);
    }
    
    private static class CinemaScreen {
        Multiplex cinema; Screen screen; ShowTime firstShow;
        CinemaScreen(Multiplex c, Screen s, ShowTime st) { cinema=c; screen=s; firstShow=st; }
    }
    
    private static void showMyBookings() {
        UIHelper.clearScreen(); showClock();
        UIHelper.printHeader("MY BOOKINGS", EmojiConstants.TICKET, BrandColors.CINEX_GOLD);
        List<Booking> bookings = DataStore.getInstance().getUserBookings(currentUser.getUserId());
        if (bookings.isEmpty()) {
            System.out.println(UIHelper.centerLine("No bookings yet!"));
        } else {
            for (int i = bookings.size()-1; i >= 0; i--) {
                Booking b = bookings.get(i); b.updateStatus();
                UIHelper.printBox("Booking #" + b.getBookingId(), new String[]{
                    EmojiConstants.CINEMA + " " + b.getMovieTitle(),
                    b.getMultiplexName() + " | Screen " + b.getScreenNumber(),
                    b.getShowTime() + " | Seats: " + String.join(", ", b.getSeats()),
                    "Status: " + b.getStatus() + " | " + b.getTimeUntilMovie(),
                    "Amount: Rs." + (int)b.getTotalAmount()
                }, BrandColors.CINEX_BLUE);
                System.out.println();
            }
        }
        UIHelper.pressEnterToContinue();
    }
    
    private static void showProfile() {
        UIHelper.clearScreen(); showClock();
        UIHelper.printHeader("MY PROFILE", EmojiConstants.PROFILE, BrandColors.CINEX_GOLD);
        UIHelper.printBox("ACCOUNT", new String[]{
            "Name: " + currentUser.getFullName(),
            "Email: " + currentUser.getEmail(),
            "Phone: " + currentUser.getPhone(),
            "Loyalty Points: " + currentUser.getLoyaltyPoints() + " pts",
            "Total Spent: Rs." + String.format("%.2f", currentUser.getTotalSpent())
        }, BrandColors.CINEX_BLUE);
        UIHelper.pressEnterToContinue();
    }
    
    private static void logout() {
        if (UIHelper.confirm("Logout?")) {
            DataStore.getInstance().removeActiveSession(currentUser.getUserId());
            currentUser.setLoggedIn(false); 
            currentUser = null;
        }
    }
    
    private static String truncate(String text, int maxLen) {
        return text.length() <= maxLen ? text : text.substring(0, maxLen-3) + "...";
    }
}