package org.example.service;

import org.example.model.Bilhete;
import org.example.repository.BilheteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// @Service: Anotação que marca esta classe como um componente de Serviço.
// O Spring vai gerenciar a criação e o ciclo de vida deste objeto.
@Service
public class BilheteService {

    @Autowired
    private BilheteRepository bilheteRepository;

    public Bilhete salvar(Bilhete bilhete) {
        return bilheteRepository.save(bilhete);
    }

    public List<Bilhete> listarTodos() {
        return bilheteRepository.findAll();
    }

    public Optional<Bilhete> buscarPorId(Long id) {
        return bilheteRepository.findById(id);
    }

    public void deletarPorId(Long id) {
        bilheteRepository.deleteById(id);
    }
}