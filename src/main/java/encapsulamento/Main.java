package encapsulamento;

public class Main {
  public static void main (String[] args) {
      Heroí heroí = new Heroí();

      System.out.println("Vida do Heroí:" + heroí.imprimeVida());
      heroí.tomardano(110);
      System.out.println("Vida do Heroí:" + heroí.imprimeVida());

  }


}
