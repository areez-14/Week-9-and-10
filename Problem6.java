import java.util.Scanner;

public class Problem6 {
    public static String checkCharacter(char ch){
        if(ch >= 'A' && ch <= 'Z'){
            ch = (char)(ch + 32);
        }
        if(ch >= 'a' && ch <= 'z'){
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                return "Vowel";
            }
            else{
                return "Consonant";
            }
        }
        else{
            return "Not a Letter";
        }
    }
    public static int[] countVowelsandConsonants(String str){
        int v= 0;
        int c= 0;

        for(int i = 0;i < str.length();i++){
            char ch = str.charAt(i);
            String res = checkCharacter(ch);

            if(res.equals("Vowel")){
                v++;
            }
            else if(res.equals("Consonant")){
                c++;
            }
        }
        return new int[]{v,c};
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = in.nextLine();

        int[] counts = countVowelsandConsonants(str);

        System.out.println();
        System.out.println("Number of Vowels: " + counts[0]);
        System.out.println("Number of Consonants: " + counts[1]);

        in.close();
    }
}
