import java.util.Scanner;

public class Problem7{
    public static boolean isPalindromeIterative(String str){
        int start = 0;
        int end = str.length() - 1;

        while(start < end){
            if(str.charAt(start) != str.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public static boolean isPalindromeRecursive(String str,int start,int end){
        if(start >= end){
            return true;
        }
        if(str.charAt(start) != str.charAt(end)){
            return false;
        }
        return isPalindromeRecursive(str, start + 1, end - 1);
    }
    public static char[] reverseString(String str){
        int n = str.length();
        char[] reversed = new char[n];

        for(int i = 0;i < n;i++){
            reversed[i] = str.charAt(n - 1 - i);
        }
        return reversed;
    }
    public static boolean isPalindromeUsingArray(String str){
        char[] original = str.toCharArray();
        char[] reversed = reverseString(str);

        for(int i = 0;i < original.length;i++){
            if(original[i] != reversed[i]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = in.nextLine();
        
        boolean res1 = isPalindromeIterative(str);
        boolean res2 = isPalindromeRecursive(str,0,str.length() - 1);
        boolean res3 = isPalindromeUsingArray(str);

        System.out.println("");
        System.out.println("Iterative Method Result: " + res1);
        System.out.println("Recursive Method Result: " + res2);
        System.out.println("Array Method Result: " + res3);

        in.close();
    }
}
