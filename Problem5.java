import java.util.Scanner;

public class Problem5 {
    public static int findLength(String str){
        int count = 0;

        try {
            while (true) { 
                str.charAt(count);
                count++;
            }
        } 
        catch (Exception e) {
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = in.next();

        int manualLength = findLength(str);
        int actualLength = str.length();

        System.out.println();
        System.out.println("Length using custom method: " + manualLength);
        System.out.println("Length using built-in method: " + actualLength);

        in.close();
    }
}
