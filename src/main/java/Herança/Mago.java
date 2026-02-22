package Herança;

public class Mago extends Personagem {

    private int mana;

    public void BolaDeFogo() {
        mana = mana - 10;
        System.out.println("lançar bola de fogo");

    }

}
