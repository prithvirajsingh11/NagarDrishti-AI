public class bitwise {
    public static void main(String[]args){
        int a = 5;
        int b = 3;
        //AND operator
        System.out.println("AND Operation:-");
        System.out.println("5 & 3 = " + (a & b));
        System.out.println("Binary: = " + Integer.toBinaryString(a & b));

        //OR operator
        System.out.println("\nOR Operation:-");
        System.out.println("5 | 3 = " + (a | b));
        System.out.println("Binary: " + Integer.toBinaryString(a | b));

        // NOT operator
        System.out.println("\nNOT Operation:-");
        System.out.println("~5 = " + (~a));
        System.out.println("Binary: " + Integer.toBinaryString(~a));

        //xor operator
        System.out.println("\nXOR Operation:-");
        System.out.println("5 ^ 3 = " + (a ^ b));
        System.out.println("Binary: " + Integer.toBinaryString(a ^ b));

        //left shift operator
        System.out.println("\nLeft shift Operator:-");
        System.out.println("5 << 1 = " + (a << b));
        System.out.println("Binary: " + Integer.toBinaryString(a << b));

        //right shift operator
        System.out.println("\nRight shift Operator:-");
        System.out.println("5 >> 1 = " + (a >> b));
        System.out.println("Binary: " + Integer.toBinaryString(a >> b));

       
    }
    
}
