public class widening {
    public static void main(String[] args){
        System.out.println("Widening");
        System.out.println("-----");
        byte bytevalue = 4;
        short shortvalue = bytevalue;
        int intvalue = shortvalue;
        long longvalue = intvalue;
        float floatvalue = longvalue;
        double doublevalue = floatvalue;
        System.out.println("int: " + intvalue);
        System.out.println("long: " + longvalue);
        System.out.println(" float: " + floatvalue);
        System.out.println("double: " + doublevalue);
        System.out.println();

    }
    
}
