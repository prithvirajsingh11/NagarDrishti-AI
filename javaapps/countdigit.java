import java.util.*;
public class countdigit {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();

        int dig = 0;
        while(n != 0){
            n = n /1000;
            dig++;
        }
        System.out.println(dig);

    }
    
}
