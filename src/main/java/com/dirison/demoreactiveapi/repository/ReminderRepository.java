package com.dirison.demoreactiveapi.repository;

import com.dirison.demoreactiveapi.model.Reminder;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReminderRepository extends ReactiveCrudRepository<Reminder, Long> {
}
