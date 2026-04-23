public class MainGateway {
    public static void main(String[] args) {
        // Upcasting: array Payment berisi EWallet dan CreditCard
        Payment[] payments = { new EWallet(), new CreditCard() }; // UPCASTING

        for (Payment pay : payments) {
            // Polymorphism: panggil process()
            pay.process(100000);

            // Downcasting: cek apakah objek adalah EWallet
            if (pay instanceof EWallet) {
                EWallet ew = (EWallet) pay; // DOWNCASTING
                ew.inputPin();
            }
        }
    }
}