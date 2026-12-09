public class purchase_amount_membership_premium_normal {
    public static void main(String[] args) {
        double purchaseAmount = 1200.0;
        String membershipType = "premium";

        double discount = 0.0;

        if (membershipType.equals("premium")) {
            discount = 0.2; // 20% discount for premium members
        } else if (membershipType.equals("normal")) {
            discount = 0.1; // 10% discount for normal members
        }

        double finalAmount = purchaseAmount - (purchaseAmount * discount);
        System.out.println("Final Amount to be paid: $" + finalAmount);
    }
}