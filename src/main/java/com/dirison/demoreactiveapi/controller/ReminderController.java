package com.dirison.demoreactiveapi.controller;

import com.dirison.demoreactiveapi.model.Reminder;
import com.dirison.demoreactiveapi.service.ReminderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/recordatorios")
public class ReminderController {
    private final ReminderService service;

    public ReminderController(ReminderService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Reminder> obtenerTodos() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Reminder>> obtenerPorId(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Mono<Reminder> crear(@RequestBody Reminder reminder) {
        return service.create(reminder);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Reminder>> actualizar(@PathVariable Long id, @RequestBody Reminder r) {
        return service.getById(id)
                .flatMap(existing -> {
                    r.setId(id);
                    return service.update(r);
                })
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> eliminar(@PathVariable Long id) {
        return service.getById(id)
                .flatMap(existing ->
                    service.delete(id).then(Mono.just(ResponseEntity.noContent().<Void>build()))
                )
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
