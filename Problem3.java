import java.util.Scanner;

public class Problem3 {

    public static String convertToUpper(String str){
        String res = "";

        for(int i = 0;i < str.length();i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                ch = (char)(ch - 32);
            }
            res += ch;
        }
        return res;
    }
    public static boolean compareStrings(String s1,String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        for(int i = 0;i < s1.length();i++){
            if(s1.charAt(i) != s2.charAt(i)){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a string: ");

        String str = in.nextLine();
        String manualUpper = convertToUpper(str);
        String builtInUpper = str.toUpperCase();
        boolean isEqual = compareStrings(manualUpper, builtInUpper);

        System.out.println();
        System.out.println("Manual Uppercase: " + manualUpper);
        System.out.println("Built-in Uppercase: " + builtInUpper);
        System.out.println("\nAre both results equal? " + isEqual);

        in.close();
    }
}
