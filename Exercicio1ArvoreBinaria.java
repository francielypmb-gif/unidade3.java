// Exercicio1ArvoreBinaria.java
import java.util.*;

class Livro {
    String titulo;
    String autor;
    int ano;

    public Livro(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }

    @Override
    public String toString() {
        return titulo + " (" + autor + ", " + ano + ")";
    }
}

class NoLivro {
    Livro livro;
    NoLivro esquerda;
    NoLivro direita;

    public NoLivro(Livro livro) {
        this.livro = livro;
    }
}

class ArvoreBinariaLivros {
    private NoLivro raiz;

    // Aqui estou usando o título para inserir como se fosse uma BST,
    // só para ter uma lógica consistente de inserção.
    public void inserir(Livro livro) {
        raiz = inserirRec(raiz, livro);
    }

    private NoLivro inserirRec(NoLivro atual, Livro livro) {
        if (atual == null) {
            return new NoLivro(livro);
        }
        if (livro.titulo.compareToIgnoreCase(atual.livro.titulo) < 0) {
            atual.esquerda = inserirRec(atual.esquerda, livro);
        } else {
            atual.direita = inserirRec(atual.direita, livro);
        }
        return atual;
    }

    // Pré-ordem: raiz, esquerda, direita
    public void preOrdem() {
        preOrdemRec(raiz);
    }

    private void preOrdemRec(NoLivro no) {
        if (no != null) {
            System.out.println(no.livro);
            preOrdemRec(no.esquerda);
            preOrdemRec(no.direita);
        }
    }

    // Em ordem: esquerda, raiz, direita
    public void emOrdem() {
        emOrdemRec(raiz);
    }

    private void emOrdemRec(NoLivro no) {
        if (no != null) {
            emOrdemRec(no.esquerda);
            System.out.println(no.livro);
            emOrdemRec(no.direita);
        }
    }

    // Pós-ordem: esquerda, direita, raiz
    public void posOrdem() {
        posOrdemRec(raiz);
    }

    private void posOrdemRec(NoLivro no) {
        if (no != null) {
            posOrdemRec(no.esquerda);
            posOrdemRec(no.direita);
            System.out.println(no.livro);
        }
    }
}

public class Exercicio1ArvoreBinaria {
    public static void main(String[] args) {
        ArvoreBinariaLivros arvore = new ArvoreBinariaLivros();

        arvore.inserir(new Livro("Java Básico", "Deitel", 2018));
        arvore.inserir(new Livro("Algoritmos", "Cormen", 2009));
        arvore.inserir(new Livro("Estruturas de Dados", "Goodrich", 2014));

        System.out.println("Pré-ordem:");
        arvore.preOrdem();

        System.out.println("\nEm ordem:");
        arvore.emOrdem();

        System.out.println("\nPós-ordem:");
        arvore.posOrdem();
    }
}