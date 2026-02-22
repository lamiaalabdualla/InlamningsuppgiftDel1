package morsekod;

import java.util.Scanner;

public class MainKlass {

    public static void main(String[] args) {

        LogikKlass morse = new LogikKlass();
        Scanner scan = new Scanner(System.in);

        // English To Mores
        System.out.println("Enter your English text:");
        String englishText = scan.nextLine();
        String morseResult = morse.englishToMorse(englishText);
        System.out.println("Morse code: " + morseResult);

        // Morse To  English
        System.out.println("Enter Morse code (separate letters with space):");
        String morseText = scan.nextLine();
        String englishResult = morse.morseToEnglish(morseText);
        System.out.println("English text: " + englishResult);
        scan.close();
    }
}
