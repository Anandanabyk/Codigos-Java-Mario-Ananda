import java.util.*;

class Pilha {
    private Stack<Integer> itens = new Stack<>();

    void empilhar(int n) { itens.push(n); }
    Integer desempilhar() { return itens.isEmpty() ? null : itens.pop(); }

    @Override
    public String toString() { return itens.toString(); }
}

public class Ex08TestaPilha {
    public static void main(String[] args) {
        Pilha P = new Pilha();
        Pilha N = new Pilha();
        Random r = new Random();

        for (int i = 0; i < 1000; i++) {
            int n = r.nextInt(201) - 100;
            if (n > 0) P.empilhar(n);
            else if (n < 0) N.empilhar(n);
            else {
                System.out.println("Zero → P:" + P.desempilhar() + " N:" + N.desempilhar());
            }
        }
    }
}
