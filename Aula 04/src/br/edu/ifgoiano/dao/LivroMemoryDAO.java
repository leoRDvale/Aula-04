package br.edu.ifgoiano.dao;

import br.edu.ifgoiano.model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroMemoryDAO implements LivroDAO {

    private static List<Livro> dados = new ArrayList<>();

    public void salvar(Livro livro) {
        livro.setId(dados.size() + 1);
        dados.add(livro);
    }

    public void atualizar(Livro livro) {
        for (int i = 0; i < dados.size(); i++) {
            if (dados.get(i).getId() == livro.getId()) {
                dados.set(i, livro);
            }
        }
    }

    public Livro buscarPorId(int id) {
        for (Livro l : dados) {
            if (l.getId() == id) {
                return l;
            }
        }
        return null;
    }

    public List<Livro> listarTodos() {
        return dados;
    }
}