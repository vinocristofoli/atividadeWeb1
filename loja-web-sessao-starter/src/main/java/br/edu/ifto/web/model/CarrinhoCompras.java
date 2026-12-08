package br.edu.ifto.web.model;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {
    private List<ItemCarrinho> itens = new ArrayList<>();

    public void addItem(ItemCarrinho item) {
        for (ItemCarrinho i : itens) {
            if (i.getProduto().getId() == item.getProduto().getId()) {
                i.quantidade += 1;
                return;
            }
        }
        itens.add(item);
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public void clear() {
        itens.clear();
    }

    public double getTotal() {
        double total = 0;
        for (ItemCarrinho item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getTotalQuantidade() {
        int total = 0;
        for (ItemCarrinho item : itens) {
            total += item.quantidade;
        }
        return total;
    }

    public void removeItem(int id) {
        throw new UnsupportedOperationException("Unimplemented method 'removeItem'");
    }
}