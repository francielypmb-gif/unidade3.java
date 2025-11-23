// Exercicio4BuscaBinaria.java

public class Exercicio4BuscaBinaria {

    public static int buscaBinaria(int[] array, int valorBuscado) {
        int inicio = 0;
        int fim = array.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (array[meio] == valorBuscado) {
                return meio;
            } else if (array[meio] < valorBuscado) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        return -1; // não encontrado
    }

    public static void main(String[] args) {
        int[] numerosOrdenados = { 10, 20, 30, 40, 50, 60 };
        int valor = 40;

        int posicao = buscaBinaria(numerosOrdenados, valor);

        if (posicao != -1) {
            System.out.println("Valor encontrado na posição: " + posicao);
        } else {
            System.out.println("Valor não encontrado.");
        }
    }
}