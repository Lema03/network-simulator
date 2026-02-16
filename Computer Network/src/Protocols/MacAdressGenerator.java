package Protocols;
import java.util.Random;
import java.util.ArrayList;

public class MacAdressGenerator {

    //First, I create a function that will generate an aleatory number or letter and convert to String if it's a number.
    private static String randomGenerator(){

        Random random = new Random();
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
    public static String macAdressGenerator(){

        String macAdress = "";
        ArrayList<String> numberStorage = new ArrayList<String>();

        for (int i = 0; i < 6; i++){
            String n1 = randomGenerator();
            String n2 = randomGenerator();
            String pair = n1 + n2;
            if (i != 5){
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
