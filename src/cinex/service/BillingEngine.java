package cinex.service;

import cinex.model.Bill;
import cinex.model.Coupon;

public class BillingEngine {
    
    public static Bill calculate(double subtotal, Coupon coupon) {
        Bill bill = new Bill();
        bill.setSubtotal(subtotal);
        
        double discount = 0;
        String code = "NONE";
        
        if (coupon != null && !coupon.isUsed() && !coupon.isExpired()) {
            if (coupon.isPercentage()) {
                discount = subtotal * (coupon.getDiscountValue() / 100.0);
            } else {
                discount = Math.min(coupon.getDiscountValue(), subtotal);
            }
            coupon.setUsed(true);
            code = coupon.getCode();
        }
        
        bill.setDiscount(discount);
        bill.setCouponUsed(code);
        
        double taxable = Math.max(0, subtotal - discount);
        double gst = taxable * Bill.GST_RATE;
        bill.setGst(gst);
        bill.setFinalAmount(taxable + gst);
        
        return bill;
    }
    
    public static Bill calculate(double subtotal) {
        return calculate(subtotal, null);
    }
}