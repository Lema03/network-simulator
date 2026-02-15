package Protocols;
import java.util.Random;
import java.util.ArrayList;

public class Gerador_Mac_Adress {

    private String macAdress;
    Random random = new Random();
    ArrayList<String> numberStorage = new ArrayList<String>();

    //First, I create a function that will generate an aleatory number or letter and convert to String if it's a number.
    String geradorAleatorios(){

        int number = random.nextInt(16);
        String numberString = "";

        if (number >= 10){
            switch (number){
                case 10:
                    numberString = "a";
                    break;
                case 11:
                    numberString = "b";
                    break;
                case 12:
                    numberString = "c";
                    break;
                case 13:
                    numberString = "d";
                    break;
                case 14:
                    numberString = "e";
                    break;
                case 15:
                    numberString = "f";
                    break;
            }
        } else {
            numberString = String.valueOf(number);
        }
        return numberString;
    }

    //Now, I create a function that will use the geradorAleatorios to generate the numbers needed to form a mac Adress.
    String macAdressGenerator(){

        for (int i = 0; i < 4; i++){
            String n1 = geradorAleatorios();
            String n2 = geradorAleatorios();
            String pair = n1 + n2;
            if (i != 3){
                pair = pair + ":";
            }
            numberStorage.add(pair);
        }

        for (String nextPair : numberStorage) {
            macAdress = macAdress + nextPair;
        }

        return macAdress;  
    }
}
