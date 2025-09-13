public class Main {
    public static void main(String[] args) {
        double balance = 5000;
        double taxRate = 0.17;
        double firstMonthBalance = balance + (balance * taxRate);
        double secondMonthBalance = firstMonthBalance + (firstMonthBalance * taxRate);
        System.out.println("First month balance: $" + firstMonthBalance);
        System.out.println("Second month balance: $" + secondMonthBalance);
    }
}