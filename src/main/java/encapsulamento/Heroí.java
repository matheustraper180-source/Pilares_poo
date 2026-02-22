package encapsulamento;

public class Heroí {
    protected int vida = 100;
public void tomardano(int dano) {
    if (dano >0 ) {
        vida = vida - dano;
    }
    if (vida <= 0) {
        vida = 0;
        System.out.println("Heroì Morreu");
    }
  }

  public int imprimeVida() {
     return vida;
  }

}
