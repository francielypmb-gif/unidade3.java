// Exercicio8MinimoBST.java

class NoBST {
    int valor;
    NoBST esquerda;
    NoBST direita;

    public NoBST(int valor) {
        this.valor = valor;
    }
}

class ArvoreBST {
    NoBST raiz;

    public void inserir(int valor) {
        raiz = inserirRec(raiz, valor);
    }

    private NoBST inserirRec(NoBST no, int valor) {
        if (no == null) return new NoBST(valor);

        if (valor < no.valor) {
            no.esquerda = inserirRec(no.esquerda, valor);
        } else {
            no.direita = inserirRec(no.direita, valor);
        }
        return no;
    }

    public Integer encontrarMinimo() {
        if (raiz == null) return null;

        NoBST atual = raiz;
        while (atual.esquerda != null) {
            atual = atual.esquerda;
        }
        return atual.valor;
    }
}

public class Exercicio8MinimoBST {
    public static void main(String[] args) {
        ArvoreBST bst = new ArvoreBST();

        // Preços de produtos, por exemplo
        bst.inserir(150);
        bst.inserir(90);
        bst.inserir(200);
        bst.inserir(50);
        bst.inserir(120);

        Integer menor = bst.encontrarMinimo();
        if (menor != null) {
            System.out.println("Produto mais barato (menor valor): " + menor);
        } else {
            System.out.println("Árvore vazia.");
        }
    }
}
