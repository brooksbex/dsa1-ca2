package dsa.dsa1_ca2.utils;

import java.util.regex.Pattern;

public class Utilities {
    public static boolean isValidIndex(LinkedList list, int idx){
        return ((idx >= 0) && (idx < list.size()));
    }

    public static boolean validRange(int numberToCheck, int min, int max) {
        return ((numberToCheck >= min) && (numberToCheck <= max));
    }

    public static boolean validRange(double numbertoCheck, double min, double max, double delta) {
        return ((numbertoCheck >= (min-delta)) && (numbertoCheck <= (max+delta)));

    }

    public static boolean validRange(double numbertoCheck, double min, double max) {
        return ((numbertoCheck >= (min) && (numbertoCheck <= (max))));

    }

    public static String truncateString(String stringToTruncate, int length){
        if (stringToTruncate != null) {
            if (stringToTruncate.length() <= length) {
                return stringToTruncate;
            } else {
                return stringToTruncate.substring(0, length);
            }
        }
        else
            return null;
    }

    public static boolean validStringlength(String strToCheck, int maxLength){
        if (strToCheck != null ){
            return strToCheck.length() <= maxLength;
        }
        return false;
    }

    public static boolean isAllDigits(String input){
        if (input.isEmpty()) return true;
        LinkedList<Character> digits = new LinkedList<Character>();
        for(int i = 0; i<10; i++){
            digits = digits.add(String.valueOf(i).charAt(0));
        }
        //System.out.println("list of digits:");
        //System.out.println(digits);
        boolean isAllDigits = true;
        for(int i=0; i<input.length(); i++){
            if(!digits.contains(input.charAt(i))){
                isAllDigits = false;
                break;
            }
        }
        return isAllDigits;
    }

    public static int addSkipDuplicates(LinkedList<String> list, String thing){
        if(list.contains(thing)){
            return list.size();
        }
        return list.add(thing).size();
    }

    public static boolean isEmail(String input){
        if(input.isEmpty()) return false;
        return Pattern.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", input);
    }

    public static String capitalize(String input){
        return Character.toUpperCase(input.charAt(0))+input.substring(1).toLowerCase();
    }
}
