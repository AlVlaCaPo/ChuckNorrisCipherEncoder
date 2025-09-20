package chucknorris;

public class Encoder {

    public static String encode(String textToEncode) {
        StringBuilder encodeText = new StringBuilder();
        for(char character : textToEncode.toCharArray()){
            encodeText.append(charToByte(character));
        }
        return toZeros(encodeText.toString()).trim();
    }

    private static String charToByte(char character){
        return String.format("%7s", Integer.toBinaryString(character)).replace(' ', '0');
    }

    private static String toZeros(String byteChar){
        StringBuilder encodeCharacter = new StringBuilder();
        int numberRepetitions = 1;
        for(int i = 0; i < byteChar.length();){
            for(int j = i + 1; j < byteChar.length(); j++){
                if(byteChar.charAt(i) == byteChar.charAt(j)){
                    numberRepetitions++;
                }else{
                    break;
                }
            }
            String patron = byteChar.charAt(i) == '0' ? "00" : "0";
            String cadena = "%s %s ".formatted(patron, "0".repeat(numberRepetitions));
            encodeCharacter.append(cadena);
            i += numberRepetitions;
            numberRepetitions = 1;
        }
        return encodeCharacter.toString();
    }
}
