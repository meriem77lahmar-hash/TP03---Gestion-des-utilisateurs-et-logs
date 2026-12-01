package edu.polytech.tp3gul.controller;


import edu.polytech.tp3gul.entity.Groupe;
import edu.polytech.tp3gul.repository.GroupeRepository;


import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/groupes")
public class GroupeController {

    private final GroupeRepository repository;

    public GroupeController(GroupeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Groupe> all() {
        return repository.findAll();
    }

    @PostMapping
    public Groupe newGroupe(@RequestBody Groupe groupe) {
        return repository.save(groupe);
    }

    @GetMapping("/{id}")
    public Groupe one(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteGroupe(@PathVariable Integer id) {
        repository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Groupe updateGroupe(@PathVariable Integer id,
                               @RequestBody Groupe newGroupe) {

        Groupe groupe = repository.findById(id).orElse(null);

        if (groupe == null) {
            return null;
        }

        groupe.setLibelle(newGroupe.getLibelle());
        groupe.setCapacite(newGroupe.getCapacite());

        return repository.save(groupe);
    }
}