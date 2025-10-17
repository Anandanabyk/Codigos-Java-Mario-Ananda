import java.util.*;

public class Ex05FilaPilha1000 {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Stack<Integer> pilha = new Stack<>();
        Random r = new Random();

        for (int i = 0; i < 1000; i++) {
            int n = r.nextInt(2000);
            if (fila.contains(n)) pilha.push(n);
            else fila.add(n);
        }

        System.out.println("Fila F (primeiros 20): " + new ArrayList<>(fila).subList(0, 20));
        System.out.println("Pilha P (primeiros 20): " + pilha.subList(0, Math.min(20, pilha.size())));
    }
}
