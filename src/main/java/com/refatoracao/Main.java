package com.refatoracao;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.adicionarLivro("O Senhor dos Anéis", "J. R. R. Tolkien", 1954);
        biblioteca.adicionarLivro("Refatoração", "Martin Fowler", 2020);

        Usuario usuario = new Usuario();
        usuario.nome = "Maria";
        usuario.idade = 21;
        usuario.email = "maria@gmail.com";

        biblioteca.realizarEmprestimo(usuario, "O Senhor dos Anéis");
        biblioteca.realizarEmprestimo(usuario, "Refatoração");

        biblioteca.listarEmprestimos();
    }
}
