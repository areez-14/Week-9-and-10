import java.util.Scanner;

public class Problem2 {

    public static String createSubstring(String str,int start,int end){
        String res = "";
        for(int i = start;i < end;i++){
            res += str.charAt(i);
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
        String txt = in.next();

        System.out.print("Enter start index: ");
        int start = in.nextInt();

        System.out.print("Enter end index: ");
        int end = in.nextInt();

        String manualSubstring = createSubstring(txt, start, end);
        String builtInSubstring = txt.substring(start, end);
        boolean isEqualCustom = compareStrings(manualSubstring, builtInSubstring);
        boolean isEqualBuiltIn = manualSubstring.equals(builtInSubstring);

        System.out.println();
        System.out.println("Manual Substring (charAt): " + manualSubstring);
        System.out.println("Built-in Substring: " + builtInSubstring);
        System.out.println("\nComparison using charAt(): " + isEqualCustom);
        System.out.println("Comparison using equals(): " + isEqualBuiltIn);

        in.close();

    }
}
