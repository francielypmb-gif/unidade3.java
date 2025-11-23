// Exercicio3BuscaLinear.java

public class Exercicio3BuscaLinear {

    public static int buscaLinear(int[] array, int valorBuscado) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == valorBuscado) {
                return i; // posição encontrada
            }
        }
        return -1; // não encontrado
    }

    public static void main(String[] args) {
        int[] contatos = { 11, 22, 33, 44, 55 };
        int numero = 33;

        int posicao = buscaLinear(contatos, numero);

        if (posicao != -1) {
            System.out.println("Número encontrado na posição: " + posicao);
        } else {
            System.out.println("Número não encontrado.");
        }
    }
}