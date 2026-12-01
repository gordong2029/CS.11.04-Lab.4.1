import java.util.Scanner;

public class Main {

    // 1. parenthesesCheck
    public static boolean parenthesesCheck(String s) {
        int bal = 0;
        for (int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c == '('){
                bal++;
            }
            else if(c ==')'){
                bal--;
            }
            if(bal<0){
                return false;
            }
        }
        return bal == 0;
    }

    // 2. reverseInteger
    public static String reverseInteger(int n) {
        String s = "";
        String str = String.valueOf(n);
        for (int i=0; i<str.length(); i++){
            char c = str.charAt(i);
            s = c + s;
        }
        return s;
    }

    public static String encryptWord(String input){
        int first = input.charAt(0);

        if(input.length() == 1){
            return String.valueOf(first);
        }
        char secondChar = input.charAt(1);
        char lastChar = input.charAt(input.length() - 1);
        String result = "" + first + lastChar;

        if(input.length() > 2){
            result += input.substring(2, input.length() - 1) + secondChar;
        }



        return result;

    }
    // 3. encryptThis
    public static String encryptThis(String input) {
        String[] words = input.split(" ");
        String result = "";

        for(int i=0;i < words.length; i++){
            if(!words[i].isEmpty()){
                result += encryptWord(words[i]);
                if(i<words.length - 1){
                    result+=" ";
                }
            }
        }

        return result;
    }

    public static String decipherWord(String input){
        String result = "";
        int i=0;
        while(i < input.length() && Character.isDigit(input.charAt(i))){
            i++;
        }
        if(i == 0){
            return input;

        }


        int charcode = Integer.parseInt(input.substring(0, i));
        char first = (char) charcode;
        String rest = input.substring(i);

        char last = rest.charAt(0);
        char second = rest.charAt(rest.length() - 1);
        result += first;
        result += second;
        if(rest.length() > 1){
            result += rest.substring(1, rest.length() - 1);
            result +=last;
        }



        return result;
    }

    // 4. decipherThis
    public static String decipherThis(String input) {

        String[] words = input.split(" ");
        String result = "";

        for(int i=0; i<words.length; i++){
            result += decipherWord(words[i]);
            if(i < words.length - 1){
                result += " ";
            }
        }

        return result;
    }

}
