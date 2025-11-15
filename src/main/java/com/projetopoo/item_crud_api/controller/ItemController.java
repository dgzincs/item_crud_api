package com.projetopoo.item_crud_api.controller;

import com.projetopoo.item_crud_api.controller.*;
import com.projetopoo.item_crud_api.Item.*;
import com.projetopoo.item_crud_api.service.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itens")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @Operation(summary = "Cadastrar um novo item")
    @PostMapping
    public ResponseEntity<Item> criar(@RequestBody Item item) {
        return ResponseEntity.status(201).body(service.salvar(item));
    }

    @Operation(summary = "Listar todos os itens")
    @GetMapping
    public List<Item> listar() {
        return service.listarTodos();
    }

    @Operation(summary = "Buscar item por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Item> buscar(@PathVariable Long id) {
        Item item = service.buscarPorId(id);
        if (item == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(item);
    }

    @Operation(summary = "Atualizar item por ID")
    @PutMapping("/{id}")
    public ResponseEntity<Item> atualizar(@PathVariable Long id, @RequestBody Item item) {
        Item atualizado = service.atualizar(id, item);
        if (atualizado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(atualizado);
    }

    @Operation(summary = "Excluir item por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletou = service.deletar(id);
        if (!deletou) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
