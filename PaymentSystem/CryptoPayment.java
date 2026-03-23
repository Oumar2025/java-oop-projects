public class CryptoPayment extends Payment {
    private String walletAddress;

    public CryptoPayment(String walletAddress) {
        this.walletAddress = walletAddress;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing cryptocurrency payment...");
        System.out.println("Wallet Address: " + maskWallet(walletAddress));
        System.out.println("Payment confirmed via Cryptocurrency.\n");
    }

    private String maskWallet(String address) {
        if (address.length() <= 6)
            return "******";
        return address.substring(0, 4) + "..." + address.substring(address.length() - 4);
    }
}
