package Devices;
import Protocols.MacAdressGenerator;
import java.util.Random;

public abstract class Basic {
    protected String nome;
    protected String macAd;
    protected String ip;

    Random random = new Random();

    public Basic (String nome){
        this.nome = nome;
        this.macAd = MacAdressGenerator.macAdressGenerator();
    }
}
