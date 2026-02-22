package morsekod;


import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TestKlass {
    @Test
    public void testALetterFromEnglishToMorse() {
        LogikKlass logic = new LogikKlass();
        String result = logic.englishToMorse("A");
        assertEquals(".-", result);
    }
    @Test
    public void testALetterFromMorseToEnglish() {
        LogikKlass logic = new LogikKlass();
        String result = logic.morseToEnglish(".-");
        assertEquals("A", result);
    }

    @Test
    public void testWordFromEnglishToMorse(){
        LogikKlass logic = new LogikKlass();
        String result = logic.englishToMorse("HEJ");
        assertEquals(".... . .--", result);
    }

    @Test
    public void testWordFromMorseToEnglish(){
        LogikKlass logic = new LogikKlass();
        String result = logic.morseToEnglish(".... . .--");
        assertEquals("HEJ", result);
    }
    @Test
    public void testEnglishToMorseCaseUpperOrLower(){
        LogikKlass logic = new LogikKlass();
        String upperCaseInput = "HEJ";
        String lowerCaseInput = "hej";
        String resultUpper =logic.englishToMorse(upperCaseInput);
        String resultLower = logic.englishToMorse(lowerCaseInput);
        assertEquals("Morse code should be the same", resultUpper, resultLower);

    }

}
