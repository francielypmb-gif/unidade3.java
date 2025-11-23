// Exercicio2ValidarBST.java

class NoInt {
    int valor;
    NoInt esquerda;
    NoInt direita;

    NoInt(int valor) {
        this.valor = valor;
    }
}

public class Exercicio2ValidarBST {

    // Verifica se uma árvore é BST usando limites mínimo/máximo
    public static boolean ehBST(NoInt raiz) {
        return ehBSTRec(raiz, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private static boolean ehBSTRec(NoInt no, int min, int max) {
        if (no == null) return true;

        if (no.valor <= min || no.valor >= max) {
            return false;
        }

        return ehBSTRec(no.esquerda, min, no.valor) &&
               ehBSTRec(no.direita, no.valor, max);
    }

    public static void main(String[] args) {
        // Montando uma árvore BST válida
        NoInt raiz = new NoInt(10);
        raiz.esquerda = new NoInt(5);
        raiz.direita = new NoInt(15);
        raiz.esquerda.esquerda = new NoInt(2);
        raiz.esquerda.direita = new NoInt(7);

        System.out.println("Árvore é BST? " + ehBST(raiz));

        // Quebrando a propriedade da BST
        raiz.direita.esquerda = new NoInt(3);
        System.out.println("Árvore é BST? " + ehBST(raiz));
    }
}