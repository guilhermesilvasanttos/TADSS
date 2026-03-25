
import java.util.ArrayList;
import java.util.List;

public class Exercicio4 {
    public  static  void main(String[]args) {
   ArrayList<Short> lista = new ArrayList<Short>();
        Thread.ofPlatform().start(new Incluir(lista));
        Thread.ofPlatform().start(new Incluir(lista));
        Thread.ofPlatform().start(new Remover(lista));
        Thread.ofPlatform().start(new Imprimir(lista));

        System.out.println(lista);

    }
}