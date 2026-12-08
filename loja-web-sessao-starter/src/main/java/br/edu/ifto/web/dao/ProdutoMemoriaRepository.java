
package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProdutoMemoriaRepository {
    private static final Map<Integer, Produto> produtos = new HashMap<>();

    static {
        produtos.put(1, new Produto(1, "Notebook", "Notebook para programação", 3500.00));
        produtos.put(2, new Produto(2, "Mouse", "Mouse ergonômico", 80.00));
        produtos.put(3, new Produto(3, "Teclado Mecânico", "Teclado mecânico RGB", 250.00));
        produtos.put(4, new Produto(4, "Monitor", "Monitor Full HD", 1200.00));
        produtos.put(5, new Produto(5, "Headset", "Headset gamer", 180.00));
    }

    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos.values());
    }

    public Produto buscarPorId(int id) {
        return produtos.get(id);
    }
}