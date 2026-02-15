package Devices;
import java.util.Random;

public abstract class Basic {
    protected String nome;
    protected String macAd;
    protected String ip;

    Random random = new Random();

    public Basic (){
        this.nome = "Unknown";
        this.macAd = "Unknown";
        this.ip = "Unknown";
    }
}
