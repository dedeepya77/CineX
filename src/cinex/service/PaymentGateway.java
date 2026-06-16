package cinex.service;

import cinex.data.DataStore;
import cinex.model.Transaction;
import cinex.model.User;
import cinex.ui.UIHelper;
import cinex.ui.BrandColors;
import cinex.ui.EmojiConstants;

public class PaymentGateway {
    
    public static boolean process(double amount, String module, User user) {
        UIHelper.clearScreen();
        UIHelper.printHeader("PAYMENT GATEWAY", EmojiConstants.MONEY, BrandColors.CINEX_GOLD);
        
        System.out.println();
        UIHelper.printCentered("AMOUNT TO PAY: Rs." + String.format("%.2f", amount), BrandColors.YELLOW);
        System.out.println();
        
        String[] methods = {"Credit/Debit Card", "UPI (Google Pay/PhonePe/Paytm)", "Net Banking", "Cancel Payment"};
        UIHelper.printDivider("SELECT PAYMENT METHOD", BrandColors.CINEX_GOLD);
        UIHelper.printMenuOptions(methods);
        
        int choice = UIHelper.getIntInput("Select method", 1, 4);
        if (choice == 4) { UIHelper.showWarning("Payment cancelled"); return false; }
        
        if (choice == 2) { UIHelper.getPassword("Enter UPI PIN"); }
        
        System.out.println();
        System.out.print(BrandColors.CYAN + "Processing payment " + BrandColors.RESET);
        for (int i = 0; i < 20; i++) { System.out.print("."); UIHelper.sleep(100); }
        System.out.println();
        
        boolean success = Math.random() < 0.90;
        
        if (success) {
            UIHelper.showSuccess("Payment Successful!");
            if (user != null) {
                DataStore.getInstance().addTransaction(
                    new Transaction(user.getUserId(), module, amount, "Payment for " + module));
                user.addSpending(amount);
            }
        } else {
            UIHelper.showError("Payment Failed! Try again.");
        }
        
        return success;
    }
}