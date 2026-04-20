import java.util.Scanner;

public class Problem1{

    public static boolean compare(String str1,String str2){
        if(str1.length() != str2.length()){
            return false;
        }
        for(int i = 0;i < str1.length();i++){
            if(str1.charAt(i) != str2.charAt(i)){
                return false;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = in.next();

        System.out.print("Enter second string: ");
        String str2 = in.next();

        boolean resultCharAt = compare(str1, str2);
        boolean resultEquals = str1.equals(str2);

        System.out.println("Result using charAt(): " + resultCharAt);
        System.out.println("Result using equals(): " + resultEquals);

        if(resultCharAt == resultEquals){
            System.out.println("Both methods give the same result");
        }
        else{
            System.out.println("Results are different");
        }
        in.close();
    }
}
