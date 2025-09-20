package chucknorris;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Decoder {

    public static String decode(String textEncode){

        if(validatePatternAndOddBlocks(textEncode)){
            StringBuilder decodedSentence = new StringBuilder();
            String[] arrayEncodedSentence = textEncode.split(" ");
            for(int i = 0; i < arrayEncodedSentence.length; i+=2){
                String character = arrayEncodedSentence[i].equals("00") ? "0" : "1";
                decodedSentence.append(character.repeat(arrayEncodedSentence[i+1].length()));
            }
            if(decodedSentence.length() % 7 == 0){
                return String.format("Decoded string: \n%s", toText(decodedSentence.toString()));
            }else{
                return "Encoded string is not valid.";
            }
        }else{
            return "Encoded string is not valid.";
        }
    }

    private static boolean validatePatternAndOddBlocks(String textEncode) {
        if (!textEncode.matches("(0{1,2} 0+)( 0{1,2} 0+)*")) {
            return false;
        }
        Pattern block = Pattern.compile("0{1,2} 0+");
        Matcher matcher = block.matcher(textEncode);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count % 2 == 1;
    }

    private static String toText(String decodedSentence){
        StringBuilder decodedByByte = new StringBuilder();
        for (int i = 0; i < decodedSentence.length(); i += 7) {
            int end = Math.min(i + 7, decodedSentence.length());
            String sentenceByte = decodedSentence.substring(i, end);
            char character = (char) Integer.parseInt(sentenceByte, 2);
            decodedByByte.append(character);
        }
        return decodedByByte.toString();
    }

}
