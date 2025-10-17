public class Ex09SomaRecursiva {
    public static int soma(int[] lista, int i) {
        if (i == lista.length) return 0;
        return lista[i] + soma(lista, i + 1);
    }

    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4};
        System.out.println("Soma = " + soma(numeros, 0));
    }
}
