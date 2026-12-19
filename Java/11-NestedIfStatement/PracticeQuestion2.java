public class PracticeQuestion2 {
    public static void main ( String [] args ) {

        int marks = 50;
        int age = 18;

        if ( marks >= 50 ) {
            System.out.println("Admission Eligible");
        } else {
            System.out.println("Marks below 50% Student are not Eligible ");
        }

        if ( age <= 15 ) {
            System.out.println("Admission Eligible");
        } else {
            System.out.println("Minimum age requirement not satisfied");
        }
    }
    
}
