package edu.polytech.tp3gul.controller;


import edu.polytech.tp3gul.entity.Logs;
import edu.polytech.tp3gul.repository.LogsRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogsController {

    private final LogsRepository repository;

    public LogsController(LogsRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Logs> all() {
        return repository.findAll();
    }

    @PostMapping
    public Logs newLog(@RequestBody Logs log) {
        return repository.save(log);
    }

    @GetMapping("/{id}")
    public Logs one(@PathVariable Integer id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteLog(@PathVariable Integer id) {
        repository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Logs updateLog(@PathVariable Integer id,
                          @RequestBody Logs newLog) {

        Logs log = repository.findById(id).orElse(null);

        if (log == null) {
            return null;
        }

        log.setDate(newLog.getDate());
        log.setContent(newLog.getContent());

        return repository.save(log);
    }
}