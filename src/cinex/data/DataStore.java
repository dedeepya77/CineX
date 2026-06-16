package cinex.data;

import cinex.model.*;
import java.util.*;

public class DataStore {
    
    private static DataStore instance;
    
    private Map<String, User> users = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Map<String, List<Booking>> userBookings = new HashMap<>();
    private Set<String> activeSessions = new HashSet<>();
    private int couponsIssued = 0, couponsRedeemed = 0;
    private double totalRevenue = 0.0;
    
    // NEW: Store booked seats per showtime
    private Map<String, List<String>> bookedSeats = new HashMap<>();
    
    private DataStore() {
        User admin = new User("Admin", "admin@cinex.com", "9999999999", "admin123");
        admin.setUserId("ADMIN001");
        users.put("admin@cinex.com", admin);
        userBookings.put("ADMIN001", new ArrayList<>());
        
        User john = new User("John", "john@cinex.com", "9876543210", "john123");
        john.setUserId("USER001");
        users.put("john@cinex.com", john);
        userBookings.put("USER001", new ArrayList<>());
    }
    
    public static DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }
    
    public boolean addUser(User user) {
        if (users.containsKey(user.getEmail())) return false;
        users.put(user.getEmail(), user);
        userBookings.put(user.getUserId(), new ArrayList<>());
        return true;
    }
    
    public User getUserByEmail(String email) { return users.get(email); }
    public User getUserByPhone(String phone) {
        for (User u : users.values()) if (u.getPhone().equals(phone)) return u;
        return null;
    }
    public int getTotalUsers() { return users.size(); }
    
    public void addActiveSession(String uid) { activeSessions.add(uid); }
    public void removeActiveSession(String uid) { activeSessions.remove(uid); }
    public int getActiveSessions() { return activeSessions.size(); }
    
    public void addTransaction(Transaction t) {
        transactions.add(t);
        totalRevenue += t.getAmount();
    }
    
    public void addBooking(Booking b) {
        bookings.add(b);
        List<Booking> ub = userBookings.get(b.getUserId());
        if (ub != null) ub.add(b);
    }
    
    public List<Booking> getUserBookings(String userId) {
        return userBookings.getOrDefault(userId, new ArrayList<>());
    }
    
    public double getTotalRevenue() { return totalRevenue; }
    public void incrementCouponsIssued() { couponsIssued++; }
    public void incrementCouponsRedeemed() { couponsRedeemed++; }
    public int getCouponsIssued() { return couponsIssued; }
    public int getCouponsRedeemed() { return couponsRedeemed; }
    
    // NEW METHODS for seat booking
    public boolean isSeatBooked(String key, String seat) {
        List<String> booked = bookedSeats.get(key);
        return booked != null && booked.contains(seat);
    }
    
    public List<String> getBookedSeats(String key) {
        return bookedSeats.getOrDefault(key, new ArrayList<>());
    }
    
    public void bookSeats(String key, List<String> seats) {
        List<String> booked = bookedSeats.getOrDefault(key, new ArrayList<>());
        booked.addAll(seats);
        bookedSeats.put(key, booked);
    }
}