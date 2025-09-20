package chucknorris;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Instanciamos Scanner para leer las entradas
        Scanner scanner = new Scanner(System.in);
        //Declaramos el loop de iteracion
        do{
            System.out.println("Please input operation (encode/decode/exit):");
            String opcion = scanner.nextLine();
            switch(opcion){
                case "encode":
                    System.out.println("Input string:");
                    String textToEncode = scanner.nextLine();
                    System.out.println("Encoded string:");
                    System.out.println(Encoder.encode(textToEncode));
                    break;
                case "decode":
                    System.out.println("Input encoded string:");
                    String textToDecode = scanner.nextLine();
                    System.out.println(Decoder.decode(textToDecode));
                    break;
                case "exit":
                    System.out.println("Bye!");
                    System.exit(0);
                    break;
                default:
                    System.out.printf("There is no '%s' operation\n", opcion);
                    break;
            }

        }while(true);

    }

}