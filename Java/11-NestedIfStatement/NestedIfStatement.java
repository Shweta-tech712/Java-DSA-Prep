public class NestedIfStatement {
    public static void main( String[] args ) {

        boolean cardInserted = true;
        boolean pinCorrect = true;

        if ( cardInserted) {
            if ( pinCorrect ) {
                System.out.println("Access Granted");
            }
        }

        boolean documentsVarified = true;
        boolean feesPaid = true;

        if ( documentsVarified ) {
            if ( feesPaid ) {
                System.out.println("Admission Granted");
            }
        }

        boolean usernameCorrect = true;
        boolean passwordCorrect = true;

        if ( usernameCorrect ) {
            if ( passwordCorrect ) {
                System.out.println("Login Successful");
            }
        }
    }
}
