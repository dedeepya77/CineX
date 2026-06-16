package cinex.service;

import java.time.Duration;
import java.time.LocalDateTime;

public class CountdownService {
    
    public static void showCountdown(LocalDateTime movieTime) {
        System.out.println("\n  Live Countdown (Press ENTER to stop):");
        System.out.print("  Movie starts in: ");
        
        while (true) {
            Duration remaining = Duration.between(LocalDateTime.now(), movieTime);
            if (remaining.isNegative()) { System.out.println("\r  MOVIE STARTED!        "); break; }
            
            long h = remaining.toHours();
            long m = remaining.toMinutes() % 60;
            long s = remaining.getSeconds() % 60;
            System.out.print("\r  Movie starts in: " + String.format("%02d:%02d:%02d", h, m, s));
            
            try {
                if (System.in.available() > 0) { System.in.read(); break; }
            } catch (Exception e) {}
            
            try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
        }
    }
    
    public static String getCountdownString(LocalDateTime movieTime) {
        Duration diff = Duration.between(LocalDateTime.now(), movieTime);
        if (diff.isNegative()) return "STARTED";
        long h = diff.toHours(), m = diff.toMinutes() % 60, s = diff.getSeconds() % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
}