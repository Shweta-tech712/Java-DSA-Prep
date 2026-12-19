public class PracticeQuestion {
    public static void main (String [] args) {

        int PIN = 1234;
        int amount = 10000;
        int balance = 5000;

        if ( PIN == 1111 ){
            if ( amount <= balance ) {
                System.out.println("Transaction Successfull");
            } else {
                System.out.println("Insufficient balance");
            }
        } else {
            System.out.println("Incorrect PIN");
        }
    }
    
}
