package cinex.multiplex;

import cinex.ui.UIHelper;
import java.util.*;

public class CinemaFoodCounter {
    
    private List<FoodItem> menu;
    private List<FoodItem> cart;
    private List<Integer> quantities;
    
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[93m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String PINK = "\u001B[38;5;201m";
    
    public CinemaFoodCounter() {
        menu = new ArrayList<>();
        cart = new ArrayList<>();
        quantities = new ArrayList<>();
        
        // POPCORN
        menu.add(new FoodItem("Classic Salted Popcorn", 199, "S", "\uD83C\uDF7F", "POPCORN"));
        menu.add(new FoodItem("Classic Salted Popcorn", 299, "M", "\uD83C\uDF7F", "POPCORN"));
        menu.add(new FoodItem("Classic Salted Popcorn", 399, "L", "\uD83C\uDF7F", "POPCORN"));
        menu.add(new FoodItem("Caramel Popcorn", 249, "S", "\uD83C\uDF7F", "POPCORN"));
        
        // BURGERS
        menu.add(new FoodItem("Chicken Burger", 199, "REG", "\uD83C\uDF54", "BURGERS"));
        menu.add(new FoodItem("Cheese Burger", 249, "REG", "\uD83C\uDF54", "BURGERS"));
        
        // FRIES
        menu.add(new FoodItem("French Fries", 149, "REG", "\uD83C\uDF5F", "FRIES"));
        menu.add(new FoodItem("Peri Peri Fries", 199, "REG", "\uD83C\uDF5F", "FRIES"));
        
        // BEVERAGES
        menu.add(new FoodItem("Coca Cola", 99, "400ml", "\uD83E\uDD64", "BEVERAGES"));
        menu.add(new FoodItem("Coca Cola", 149, "600ml", "\uD83E\uDD64", "BEVERAGES"));
        
        // SNACKS
        menu.add(new FoodItem("Nachos with Salsa", 179, "REG", "\uD83C\uDF2E", "SNACKS"));
        
        // DESSERTS
        menu.add(new FoodItem("Ice Cream", 89, "SCOOP", "\uD83C\uDF66", "DESSERTS"));
    }
    
    public void addItem(int index) {
        if (index < 0 || index >= menu.size()) return;
        FoodItem item = menu.get(index);
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).equals(item)) { quantities.set(i, quantities.get(i) + 1); return; }
        }
        cart.add(item);
        quantities.add(1);
    }
    
    public double getTotal() {
        double t = 0;
        for (int i = 0; i < cart.size(); i++) t += cart.get(i).getPrice() * quantities.get(i);
        return t;
    }
    
    public boolean isEmpty() { return cart.isEmpty(); }
    public List<FoodItem> getCart() { return cart; }
    public List<Integer> getQuantities() { return quantities; }
    
    public String[] getReceiptLines() {
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < cart.size(); i++) {
            FoodItem item = cart.get(i);
            lines.add(item.getEmoji() + " " + item.getName() + " (" + item.getSize() + 
                     ") x" + quantities.get(i) + " = Rs." + (int)(item.getPrice() * quantities.get(i)));
        }
        return lines.toArray(new String[0]);
    }
    
    public void displayMenu() {
        String borderColor = CYAN;
        
        System.out.println();
        System.out.println(UIHelper.centerLine(borderColor + "+" + rpt('-', 75) + "+" + RESET));
        System.out.println(UIHelper.centerLine(borderColor + "|" + RESET + 
            padBoth("\uD83C\uDF7F CINEMA FOOD COUNTER \uD83C\uDF7F", 75) + borderColor + "|" + RESET));
        System.out.println(UIHelper.centerLine(borderColor + "+" + rpt('-', 75) + "+" + RESET));
        System.out.println();
        
        String currentCategory = "";
        for (int i = 0; i < menu.size(); i++) {
            FoodItem item = menu.get(i);
            
            // Print category header when category changes
            if (!item.getCategory().equals(currentCategory)) {
                currentCategory = item.getCategory();
                System.out.println();
                System.out.println(UIHelper.centerLine(PINK + BOLD + "  ── " + currentCategory + " ──" + RESET));
            }
            
            String line = String.format("  [%2d]  %s %-35s %-8s %sRs.%-4d%s",
                i + 1, item.getEmoji(), item.getName(), 
                "(" + item.getSize() + ")", GREEN, (int)item.getPrice(), RESET);
            System.out.println(UIHelper.centerLine(line));
        }
        System.out.println();
        System.out.println(UIHelper.centerLine("  [" + (menu.size() + 1) + "]  " + RED + "DONE ORDERING" + RESET));
        
        if (!isEmpty()) {
            System.out.println();
            System.out.println(UIHelper.centerLine(YELLOW + "  CART: " + cart.size() + 
                " items | Rs." + (int)getTotal() + RESET));
        }
    }
    
    public void interactiveOrder() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            UIHelper.clearScreen();
            displayMenu();
            System.out.println();
            System.out.print(UIHelper.centerLine("Select item (or " + (menu.size() + 1) + " to finish): "));
            int ch;
            try { ch = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { continue; }
            
            if (ch == menu.size() + 1) break;
            if (ch < 1 || ch > menu.size()) continue;
            
            // Ask for quantity
            System.out.print(UIHelper.centerLine("Quantity: "));
            int qty;
            try { qty = Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { qty = 1; }
            if (qty < 1) qty = 1;
            
            // Add multiple times
            FoodItem item = menu.get(ch - 1);
            for (int i = 0; i < qty; i++) {
                addItem(ch - 1);
            }
            
            UIHelper.showSuccess("Added " + qty + "x " + item.getName() + " (" + item.getSize() + ")");
        }
    }
    
    private static String rpt(char c, int t) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < t; i++) sb.append(c);
        return sb.toString();
    }
    
    private static String padBoth(String t, int w) {
        int p = (w - t.length()) / 2, e = (w - t.length()) % 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < p; i++) sb.append(" "); sb.append(t);
        for (int i = 0; i < p + e; i++) sb.append(" ");
        return sb.toString();
    }
    
    public static class FoodItem {
        private String name, size, emoji, category;
        private double price;
        public FoodItem(String n, double p, String s, String e, String cat) { 
            name=n; price=p; size=s; emoji=e; category=cat;
        }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public String getSize() { return size; }
        public String getEmoji() { return emoji; }
        public String getCategory() { return category; }
        @Override public boolean equals(Object o) {
            if (!(o instanceof FoodItem)) return false;
            FoodItem f = (FoodItem) o;
            return name.equals(f.name) && size.equals(f.size);
        }
        @Override public int hashCode() { return Objects.hash(name, size); }
    }
}