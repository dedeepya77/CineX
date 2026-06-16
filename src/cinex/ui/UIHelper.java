package cinex.ui;

import cinex.model.User;
import java.util.Scanner;

public class UIHelper {
    
    public static final Scanner SCANNER = new Scanner(System.in);
    public static final int CONSOLE_WIDTH = 156;
    public static final int BOX_WIDTH = 90;
    
    // ==================== SCREEN ====================
    
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    public static void sleep(int millis) {
        try { Thread.sleep(millis); } 
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
    
    public static void hideCursor() { System.out.print("\033[?25l"); }
    public static void showCursor() { System.out.print("\033[?25h"); }
    
    // ==================== CENTERING ====================
    
    public static int visibleLength(String text) {
        return text.replaceAll("\u001B\\[[;\\d]*m", "").length();
    }
    
    public static String centerLine(String text) {
        int pad = (CONSOLE_WIDTH - visibleLength(text)) / 2;
        if (pad < 0) pad = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < pad; i++) sb.append(" ");
        return sb.append(text).toString();
    }
    
    public static String centerInBox(String text, int boxWidth) {
        int len = visibleLength(text);
        int pad = (boxWidth - len) / 2;
        int extra = (boxWidth - len) % 2;
        if (pad < 0) pad = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < pad; i++) sb.append(" ");
        sb.append(text);
        for (int i = 0; i < pad + extra; i++) sb.append(" ");
        return sb.toString();
    }
    
    public static void printCentered(String text, String color) {
        System.out.println(centerLine(color + text + BrandColors.RESET));
    }
    
    // ==================== BOXES ====================
    
    public static void printHeader(String title, String emoji, String borderColor) {
        clearScreen();
        String full = emoji + " " + title + " " + emoji;
        int boxW = Math.min(BOX_WIDTH, visibleLength(full) + 10);
        
        String top = borderColor + "╔" + repeatChar('═', boxW - 2) + "╗" + BrandColors.RESET;
        String mid = borderColor + "║" + BrandColors.RESET + 
                    centerInBox(BrandColors.BOLD + full + BrandColors.RESET, boxW - 2) +
                    borderColor + "║" + BrandColors.RESET;
        String bot = borderColor + "╚" + repeatChar('═', boxW - 2) + "╝" + BrandColors.RESET;
        
        System.out.println();
        System.out.println(centerLine(top));
        System.out.println(centerLine(mid));
        System.out.println(centerLine(bot));
        System.out.println();
    }
    
    public static void printBox(String title, String[] content, String borderColor) {
        int boxW = BOX_WIDTH;
        
        String top = borderColor + "┌" + repeatChar('─', boxW - 2) + "┐" + BrandColors.RESET;
        System.out.println(centerLine(top));
        
        if (title != null && !title.isEmpty()) {
            String t = borderColor + "│" + BrandColors.RESET +
                      centerInBox(BrandColors.BOLD + title + BrandColors.RESET, boxW - 2) +
                      borderColor + "│" + BrandColors.RESET;
            System.out.println(centerLine(t));
            String sep = borderColor + "├" + repeatChar('─', boxW - 2) + "┤" + BrandColors.RESET;
            System.out.println(centerLine(sep));
        }
        
        if (content != null) {
            for (String line : content) {
                int right = boxW - visibleLength(line) - 3;
                if (right < 0) right = 0;
                String cl = borderColor + "│" + BrandColors.RESET + " " + line +
                           repeatChar(' ', right) + borderColor + "│" + BrandColors.RESET;
                System.out.println(centerLine(cl));
            }
        }
        
        String bot = borderColor + "└" + repeatChar('─', boxW - 2) + "┘" + BrandColors.RESET;
        System.out.println(centerLine(bot));
    }
    
    public static void printDivider(String text, String color) {
        int rem = BOX_WIDTH - text.length() - 4;
        int left = rem / 2, right = rem - left;
        String d = color + repeatChar('─', left) + " " + BrandColors.BOLD + text +
                  BrandColors.RESET + color + " " + repeatChar('─', right) + BrandColors.RESET;
        System.out.println(centerLine(d));
    }
    
    public static void printSeparator(String color) {
        System.out.println(centerLine(color + repeatChar('─', BOX_WIDTH) + BrandColors.RESET));
    }
    
    // ==================== MENU ====================
    
    public static void printMenuOptions(String[] options) {
        for (int i = 0; i < options.length; i++) {
            System.out.println("    [" + (i + 1) + "] " + options[i]);
        }
    }
    
    public static void printStatusBar(String left, String center, String right) {
        int w = CONSOLE_WIDTH / 3;
        String l = String.format("%-" + w + "s", left);
        String c = centerInBox(center, w);
        String r = String.format("%" + w + "s", right);
        String bar = l + c + r;
        String sep = BrandColors.CINEX_GOLD + repeatChar('─', CONSOLE_WIDTH) + BrandColors.RESET;
        System.out.println(sep);
        System.out.println(BrandColors.CYAN + bar + BrandColors.RESET);
        System.out.println(sep);
    }
    
    public static void printUserHeader(User user) {
        int coupons = (user != null && user.getCouponWallet() != null) ? 
                     user.getAvailableCoupons(null).size() : 0;
        String name = user != null ? user.getFullName() : "Guest";
        double spent = user != null ? user.getTotalSpent() : 0.0;
        printStatusBar("  " + name, coupons + " Coupons", 
                      "Spent: Rs." + String.format("%.2f", spent) + "  ");
    }
    
    // ==================== INPUT ====================
    
    public static String getInput(String prompt) {
        System.out.print(BrandColors.MAGENTA + "\n> " + prompt + ": " + BrandColors.RESET);
        return SCANNER.nextLine();
    }
    
    public static String getPassword(String prompt) {
        System.out.print(BrandColors.MAGENTA + "\n> " + prompt + ": " + BrandColors.RESET);
        return SCANNER.nextLine();
    }
    
    public static int getIntInput(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(BrandColors.MAGENTA + "\n> " + prompt + ": " + BrandColors.RESET);
                int v = Integer.parseInt(SCANNER.nextLine());
                if (v >= min && v <= max) return v;
                System.out.println(BrandColors.RED + "  Enter " + min + "-" + max + BrandColors.RESET);
            } catch (NumberFormatException e) {
                System.out.println(BrandColors.RED + "  Enter a number" + BrandColors.RESET);
            }
        }
    }
    
    public static boolean confirm(String message) {
        System.out.print(BrandColors.YELLOW + "\n? " + message + " (Y/N): " + BrandColors.RESET);
        return SCANNER.nextLine().trim().toUpperCase().startsWith("Y");
    }
    
    public static void pressEnterToContinue() {
        System.out.print(BrandColors.CYAN + "\nPress ENTER to continue..." + BrandColors.RESET);
        SCANNER.nextLine();
    }
    
    // ==================== NOTIFICATIONS ====================
    
    public static void showSuccess(String message) {
        System.out.println(BrandColors.GREEN + "\n" + EmojiConstants.SUCCESS + " " + message + BrandColors.RESET);
        sleep(1000);
    }
    
    public static void showError(String message) {
        System.out.println(BrandColors.RED + "\n" + EmojiConstants.ERROR + " " + message + BrandColors.RESET);
        sleep(1500);
    }
    
    public static void showWarning(String message) {
        System.out.println(BrandColors.YELLOW + "\n" + EmojiConstants.WARNING + " " + message + BrandColors.RESET);
        sleep(1000);
    }
    
    public static void showInfo(String message) {
        System.out.println(BrandColors.CYAN + "\n" + EmojiConstants.INFO + " " + message + BrandColors.RESET);
        sleep(800);
    }
    
    // ==================== UTILITY ====================
    
    public static String repeatChar(char c, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) sb.append(c);
        return sb.toString();
    }

    // Display real-time clock in top-right corner
    
    public static void showRealTime() {
        String time = java.time.LocalDateTime.now()
            .format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy | hh:mm:ss a"));
        String clock = BrandColors.CYAN + "  " + time + "  " + BrandColors.RESET;
        System.out.println(centerLine(clock));
    }
}