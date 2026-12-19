public class NestedIfStatement {
    public static void main(String [] args) {

        int marks = 85;
        if ( marks >= 35 ) {
            if ( marks >= 75 ) {
                System.out.println("Passed with Distinction");
            } else {
                System.out.println("Pass");
            }
        } else {
            System.out.println("Fail");
        }
    }
    
}
