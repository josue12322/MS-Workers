package com.payments.hrworker.repositories;

import com.payments.hrworker.entites.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepository extends JpaRepository<Worker, Long> {
}
