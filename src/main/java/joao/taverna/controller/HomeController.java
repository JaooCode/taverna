package joao.taverna.controller;

import joao.taverna.entity.Personagem;
import joao.taverna.repository.PersonagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/personagem")
@CrossOrigin(origins = "*")
public class HomeController { // AJUSTADO: Agora combina perfeitamente com o nome do arquivo HomeController.java

    @Autowired
    private PersonagemRepository repository;

    // GET: http://localhost:8080/personagem
    @GetMapping
    public List<Personagem> listar() {
        return repository.findAll();
    }

    // POST: http://localhost:8080/personagem
    @PostMapping
    public Personagem salvar(@RequestBody Personagem personagem) {
        return repository.save(personagem);
    }

    // PUT: http://localhost:8080/personagem/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Personagem> atualizar(@PathVariable Long id, @RequestBody Personagem dadosAtualizados) {
        return repository.findById(id)
                .map(personagem -> {
                    personagem.setNome(dadosAtualizados.getNome());
                    personagem.setClasse(dadosAtualizados.getClasse());
                    personagem.setNivel(dadosAtualizados.getNivel());
                    Personagem updated = repository.save(personagem);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: http://localhost:8080/personagem/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}