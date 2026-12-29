import java.util.Scanner;
public class prime {
    public static void main(String[] args){
     Scanner scn = new Scanner(System.in);
        int low = scn.nextInt();
        int high = scn.nextInt();
        for(int a = low; a <= high; a++){
            int count = 0;
             for( int div = 2; div * div <= a; div++){    
                if( a % div == 0){
                    count++;
                    break;      

    }
}

            if( count == 0){
                System.out.println(a);
            }
        }
    }
}

        
    


