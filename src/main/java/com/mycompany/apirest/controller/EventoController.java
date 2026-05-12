package com.mycompany.apirest.controller;

import com.mycompany.apirest.model.Evento;
import com.mycompany.apirest.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoRepository repository; 

    @PostMapping("/cadastrar")
    public Object cadastrar(@RequestBody Evento e) {
        if (e.getTitulo() == null || e.getTitulo().isEmpty() || 
            e.getOrganizador() == null || e.getOrganizador().isEmpty() ||
            e.getValorIngresso() == null || e.getValorIngresso() < 0 ||
            e.getVagasDisponiveis() == null || e.getVagasDisponiveis() < 0) {
            return "Erro: Verifique se todos os campos estão preenchidos e se os valores não são negativos.";
        }
        
        e.setStatus("ABERTO");
        return repository.save(e);
    }

    @GetMapping("/listar")
    public List<Evento> listar() {
        return repository.findAll();
    }

    @GetMapping("/buscar/{id}")
    public Object buscar(@PathVariable Integer id) {
        return repository.findById(id).orElse(null); 
    }

    @PutMapping("/atualizar/{id}")
    public String atualizar(@PathVariable Integer id, @RequestBody Evento novo) {
        if (!repository.existsById(id)) return "Evento não encontrado para atualizar.";
        
        novo.setId(id);
        repository.save(novo);
        return "Evento atualizado com sucesso!";
    }

    @DeleteMapping("/remover/{id}")
    public String remover(@PathVariable Integer id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Evento removido com sucesso!";
        }
        return "Evento não encontrado para remover.";
    }

    @PatchMapping("/encerrar/{id}")
    public String encerrar(@PathVariable Integer id) {
        Evento e = repository.findById(id).orElse(null);
        if (e != null) {
            e.setStatus("ENCERRADO");
            repository.save(e);
            return "O evento foi encerrado.";
        }
        return "Evento não encontrado.";
    }

    @GetMapping("/abertos")
    public List<Evento> listarAbertos() {
        return repository.findByStatus("ABERTO");
    }

    @GetMapping("/categoria/{categoria}")
    public List<Evento> porCategoria(@PathVariable String categoria) {
        return repository.findByCategoria(categoria);
    }

    @GetMapping("/organizador/{organizador}")
    public List<Evento> porOrganizador(@PathVariable String organizador) {
        return repository.findByOrganizador(organizador);
    }

    @GetMapping("/data")
    public List<Evento> abertosPorData() {
        return repository.findByStatusOrderByDataEventoAsc("ABERTO");
    }
}