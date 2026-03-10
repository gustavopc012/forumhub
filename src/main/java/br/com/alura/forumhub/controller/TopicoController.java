package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.model.Topico;
import br.com.alura.forumhub.repository.TopicoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Topico> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Topico criar(@RequestBody Topico topico) {
        return repository.save(topico);
    }

    @GetMapping("/{id}")
    public Topico buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Topico atualizar(@PathVariable Long id, @RequestBody Topico topico) {
        Topico existente = repository.findById(id).orElse(null);

        if (existente != null) {
            existente.setTitulo(topico.getTitulo());
            existente.setMensagem(topico.getMensagem());
            existente.setAutor(topico.getAutor());
            existente.setCurso(topico.getCurso());

            return repository.save(existente);
        }

        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}