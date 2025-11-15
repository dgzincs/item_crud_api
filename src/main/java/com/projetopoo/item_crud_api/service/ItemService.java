package com.projetopoo.item_crud_api.service;

import com.projetopoo.item_crud_api.repository.*;
import com.projetopoo.item_crud_api.Item.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public Item salvar(Item item) {
        return repository.save(item);
    }

    public List<Item> listarTodos() {
        return repository.findAll();
    }

    public Item buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Item atualizar(Long id, Item novoItem) {
        return repository.findById(id).map(item -> {
            item.setNome(novoItem.getNome());
            item.setPreco(novoItem.getPreco());
            return repository.save(item);
        }).orElse(null);
    }

    public boolean deletar(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}