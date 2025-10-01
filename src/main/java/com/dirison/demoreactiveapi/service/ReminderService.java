package com.dirison.demoreactiveapi.service;

import com.dirison.demoreactiveapi.model.Reminder;
import com.dirison.demoreactiveapi.repository.ReminderRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ReminderService {
    private final ReminderRepository repo;

    public ReminderService(ReminderRepository repo) {
        this.repo = repo;
    }

    public Flux<Reminder> getAll() {
        return repo.findAll();
    }

    public Mono<Reminder> getById(Long id) {
        return repo.findById(id);
    }

    public Mono<Reminder> create(Reminder reminder) {
        return repo.save(reminder);
    }

    public Mono<Reminder> update(Reminder reminder) {
        return repo.save(reminder);
    }

    public Mono<Void> delete(Long id) {
        return repo.deleteById(id);
    }
}
