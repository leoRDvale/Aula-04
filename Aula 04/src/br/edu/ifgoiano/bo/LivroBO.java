package br.edu.ifgoiano.bo;

import br.edu.ifgoiano.dao.LivroDAO;
import br.edu.ifgoiano.dao.LivroMemoryDAO;
import br.edu.ifgoiano.model.Livro;

import java.util.List;

public class LivroBO {

    private LivroDAO livroDAO = new LivroMemoryDAO();

    public void cadastrarLivro(String titulo, String autor) throws Exception {

        if (titulo == null || titulo.isEmpty()) {
            throw new Exception("Título não pode ser vazio");
        }

        Livro livro = new Livro(titulo, autor);
        livroDAO.salvar(livro);
    }

    public List<Livro> listarLivros() {
        return livroDAO.listarTodos();
    }
}