public class logical {
    public static void main(String[]args ){
        //logical AND operator
        System.out.println(104 > 100 && 100 < 200);
        boolean isAdult = true;
        boolean isfemale = false;
        boolean gender = isAdult && isfemale;
        System.out.println("is it adult female? " + gender);

        //logical OR operator 
        System.out.println(104 > 100 || 100 < 200);
        boolean isAdult1 = true;
        boolean isfemale1 = false;
        boolean gender1 = isAdult1 || isfemale1;
        System.out.println("is it adult female? " + gender1);

        //logical NOT operator
        System.out.println(!(104 > 100));
        boolean isAdult2 = false;
        boolean isfemale2 = true;
        boolean gender2 = !(isAdult2 && isfemale2);
        System.out.println("is it adult or not female ? " + gender2);

        
    }
    
}
