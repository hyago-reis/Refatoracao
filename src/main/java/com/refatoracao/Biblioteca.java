package com.refatoracao;

import java.util.ArrayList;

public class Biblioteca {

    private static final String DATA_PADRAO_EMPRESTIMO = "10/09/2025";

    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarLivro(String titulo, String autor, int ano) {
        livros.add(criarLivro(titulo, autor, ano));
    }

    public void realizarEmprestimo(Usuario usuario, String tituloLivro) {
        for (Livro livro : livros) {
            if (livro.titulo.equals(tituloLivro) && livro.disponivel) {
                emprestimos.add(novoEmprestimo(usuario, livro));
                livro.disponivel = false;
                System.out.println("Emprestimo realizado:" + usuario.nome + " pegou " + livro.titulo);
            }
        }
        System.out.println("Livro não disponível");
    }

    public void listarEmprestimos() {
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(
                    "Usuário: " + emprestimo.usuario.nome + " - Livro: " + emprestimo.livro.titulo + " - Data: "
                            + emprestimo.data);
        }
    }

    public void relatorioLivros() {
        for (Livro livro : livros) {
            System.out.println(livro.titulo + " - " + livro.autor + " (" + livro.ano + ")");
        }
    }

    private static Livro criarLivro(String titulo, String autor, int ano) {
        Livro livro = new Livro();
        livro.titulo = titulo;
        livro.autor = autor;
        livro.ano = ano;
        livro.disponivel = true;
        return livro;
    }

    private Emprestimo novoEmprestimo(Usuario usuario, Livro livro) {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.usuario = usuario;
        emprestimo.livro = livro;
        emprestimo.data = DATA_PADRAO_EMPRESTIMO;
        return emprestimo;
    }
}
