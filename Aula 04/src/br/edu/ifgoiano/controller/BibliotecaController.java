package br.edu.ifgoiano.controller;

import br.edu.ifgoiano.bo.*;
import br.edu.ifgoiano.model.Livro;

import java.util.List;

public class BibliotecaController {

    private LivroBO livroBO = new LivroBO();
    private EmprestimoBO emprestimoBO = new EmprestimoBO();

    public String cadastrarLivro(String titulo, String autor) {
        try {
            livroBO.cadastrarLivro(titulo, autor);
            return "Livro cadastrado com sucesso!";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public List<Livro> listarLivros() {
        return livroBO.listarLivros();
    }

    public String realizarEmprestimo(int idLivro, String leitor) {
        try {
            emprestimoBO.realizarEmprestimo(idLivro, leitor);
            return "Empréstimo realizado!";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public String devolverLivro(int idLivro) {
        try {
            emprestimoBO.devolverLivro(idLivro);
            return "Livro devolvido!";
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}