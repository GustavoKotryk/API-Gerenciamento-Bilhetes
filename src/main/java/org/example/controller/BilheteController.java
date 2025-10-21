package org.example.controller;

import org.example.model.Bilhete;
import org.example.service.BilheteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController

@RequestMapping("/api/bilhetes")
public class BilheteController {

    @Autowired
    private BilheteService bilheteService;

    @PostMapping
    public ResponseEntity<Bilhete> criarBilhete(@RequestBody Bilhete bilhete) {
        Bilhete novoBilhete = bilheteService.salvar(bilhete);
        return new ResponseEntity<>(novoBilhete, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Bilhete>> listarTodosBilhetes() {
        List<Bilhete> bilhetes = bilheteService.listarTodos();
        return new ResponseEntity<>(bilhetes, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bilhete> buscarBilhetePorId(@PathVariable Long id) {
        Optional<Bilhete> bilhete = bilheteService.buscarPorId(id);

        return bilhete.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bilhete> atualizarBilhete(@PathVariable Long id, @RequestBody Bilhete bilheteDetalhes) {
        return bilheteService.buscarPorId(id)
                .map(bilheteExistente -> {
                    bilheteExistente.setTitulo(bilheteDetalhes.getTitulo());
                    bilheteExistente.setAssunto(bilheteDetalhes.getAssunto());
                    bilheteExistente.setPrioridade(bilheteDetalhes.getPrioridade());
                    bilheteExistente.setStatus(bilheteDetalhes.getStatus());
                    Bilhete bilheteAtualizado = bilheteService.salvar(bilheteExistente);
                    return new ResponseEntity<>(bilheteAtualizado, HttpStatus.OK);
                })
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND)); // Se não encontrar, retorna 404.
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarBilhete(@PathVariable Long id) {
        if (bilheteService.buscarPorId(id).isPresent()) {
            bilheteService.deletarPorId(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}