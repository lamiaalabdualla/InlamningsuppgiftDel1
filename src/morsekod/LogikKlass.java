package morsekod;

import java.util.HashMap;
import java.util.Scanner;

public class LogikKlass {
    private HashMap<String, String> englishToMorseMap = new HashMap<>();
    private HashMap<String, String> morseToEnglishMap = new HashMap<>();
    Scanner scan = new Scanner(System.in);

    public LogikKlass() {
        //Morse to English
        morseToEnglishMap.put(".-", "A");
        morseToEnglishMap.put("-...", "B");
        morseToEnglishMap.put("-.-.", "C");
        morseToEnglishMap.put("-..", "D");
        morseToEnglishMap.put(".", "E");
        morseToEnglishMap.put("..-.", "F");
        morseToEnglishMap.put("--.", "G");
        morseToEnglishMap.put("....", "H");
        morseToEnglishMap.put("..", "I");
        morseToEnglishMap.put(".---", "J");
        morseToEnglishMap.put("-.-", "K");
        morseToEnglishMap.put(".-..", "L");
        morseToEnglishMap.put("--", "M");
        morseToEnglishMap.put("-.", "N");
        morseToEnglishMap.put("---", "O");
        morseToEnglishMap.put(".--.", "P");
        morseToEnglishMap.put("--.-", "Q");
        morseToEnglishMap.put(".-.", "R");
        morseToEnglishMap.put("...", "S");
        morseToEnglishMap.put("-", "T");
        morseToEnglishMap.put("..-", "U");
        morseToEnglishMap.put("...-", "V");
        morseToEnglishMap.put(".--", "W");
        morseToEnglishMap.put("-..-", "X");
        morseToEnglishMap.put("-.--", "Y");
        morseToEnglishMap.put("--..", "Z");

        //English to Morse
        englishToMorseMap.put("A", ".-");
        englishToMorseMap.put("B", "-...");
        englishToMorseMap.put("C", "-.-.");
        englishToMorseMap.put("D", "-..");
        englishToMorseMap.put("E", ".");
        englishToMorseMap.put("F", "..-.");
        englishToMorseMap.put("G", "--.");
        englishToMorseMap.put("H", "....");
        englishToMorseMap.put("I", "..");
        englishToMorseMap.put("J", ".---");
        englishToMorseMap.put("K", "-.-");
        englishToMorseMap.put("L", ".-..");
        englishToMorseMap.put("M", "--");
        englishToMorseMap.put("N", "-.");
        englishToMorseMap.put("O", "---");
        englishToMorseMap.put("P", ".--.");
        englishToMorseMap.put("Q", "--.-");
        englishToMorseMap.put("R", ".-.");
        englishToMorseMap.put("S", "...");
        englishToMorseMap.put("T", "-");
        englishToMorseMap.put("U", "..-");
        englishToMorseMap.put("V", "...-");
        englishToMorseMap.put("W", ".--");
        englishToMorseMap.put("X", "-..-");
        englishToMorseMap.put("Y", "-.--");
        englishToMorseMap.put("Z", "--..");
    }


    public String englishToMorse(String text) {
        String result = "";
        text = text.toUpperCase();
        for (int i = 0; i < text.length(); i++) {
            String letter = "" + text.charAt(i);
            result = result + englishToMorseMap.get(letter) + " ";
        }
        return result.trim();
    }

    public String morseToEnglish(String text) {
    String result = "";
    String[] letters = text.split(" ");
    for (int i = 0; i < letters.length; i++) {
        String letter = letters[i];
        result = result + morseToEnglishMap.get(letter);
//        String code = morseToEnglishMap.get(letter);
//        if (code != null) {
//            result = result + code;
//        }
    }
    return result.trim();
}

}