package cinex.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    
    private String userId;
    private String fullName;
    private String email;
    private String phone;
    private String password;
    private List<Coupon> couponWallet;
    private double totalSpent;
    private boolean loggedIn;
    
    public User() {
        this.couponWallet = new ArrayList<>();
        this.totalSpent = 0.0;
        this.loggedIn = false;
    }
    
    public User(String fullName, String email, String phone, String password) {
        this();
        this.userId = "USER" + System.currentTimeMillis() % 100000;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    private int loyaltyPoints;

    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void addLoyaltyPoints(int pts) { this.loyaltyPoints += pts; }
    public void redeemLoyaltyPoints(int pts) { this.loyaltyPoints -= pts; }
    
    public String getUserId() { return userId; }
    public void setUserId(String id) { this.userId = id; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String name) { this.fullName = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getPassword() { return password; }
    public void setPassword(String pw) { this.password = pw; }
    
    public List<Coupon> getCouponWallet() { return couponWallet; }
    
    public double getTotalSpent() { return totalSpent; }
    public void setTotalSpent(double s) { this.totalSpent = s; }
    
    public boolean isLoggedIn() { return loggedIn; }
    public void setLoggedIn(boolean li) { this.loggedIn = li; }
    
    public void addCoupon(Coupon c) { couponWallet.add(c); }
    
    public List<Coupon> getAvailableCoupons(Coupon.CouponType type) {
        List<Coupon> avail = new ArrayList<>();
        for (Coupon c : couponWallet) {
            if (!c.isUsed() && !c.isExpired()) {
                if (type == null || c.getType() == Coupon.CouponType.ALL || c.getType() == type) {
                    avail.add(c);
                }
            }
        }
        return avail;
    }
    
    public int getActiveCouponCount() {
        int count = 0;
        for (Coupon c : couponWallet) {
            if (!c.isUsed() && !c.isExpired()) count++;
        }
        return count;
    }
    
    public void addSpending(double amount) { this.totalSpent += amount; }
}