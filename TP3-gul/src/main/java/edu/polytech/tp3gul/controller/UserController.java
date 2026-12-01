package edu.polytech.tp3gul.controller;


import edu.polytech.tp3gul.entity.Groupe;
import edu.polytech.tp3gul.entity.User;
import edu.polytech.tp3gul.repository.GroupeRepository;
import edu.polytech.tp3gul.repository.UserRepository;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;
    private final GroupeRepository groupeRepository;

    public UserController(UserRepository repository , GroupeRepository groupeRepository) {
        this.repository = repository;
        this.groupeRepository = groupeRepository;
    }

    @GetMapping
    public List<User> all() {
        return repository.findAll();
    }

    @PostMapping
    public User newUser(@RequestBody User user) {
        return repository.save(user);
    }

    @GetMapping("/{id}")
    public User one(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Integer id) {
        repository.deleteById(id);
    }
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Integer id,
                           @RequestBody User newUser) {

        User user = repository.findById(id).orElse(null);

        if (user == null) {
            return null;
        }

        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());

        return repository.save(user);
    }

    @PostMapping("/{userId}/groupes/{groupeId}")
    public User ajouterAuGroupe(@PathVariable Integer userId,
                              @PathVariable Integer groupeId) {
        User user = repository.findById(userId).orElse(null);
        Groupe groupe = groupeRepository.findById(groupeId).orElse(null);

        if (user == null || groupe == null) {
            return null;
        }

        if (user.getGroupes() == null) {
            user.setGroupes(new ArrayList<>());
        }

        user.getGroupes().add(groupe);
        return repository.save(user);
    }

}