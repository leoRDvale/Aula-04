package br.edu.ifgoiano.dao;

import br.edu.ifgoiano.model.Emprestimo;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoMemoryDAO implements EmprestimoDAO {

    private static List<Emprestimo> dados = new ArrayList<>();

    public void salvar(Emprestimo e) {
        e.setId(dados.size() + 1);
        dados.add(e);
    }

    public List<Emprestimo> listarTodos() {
        return dados;
    }
}