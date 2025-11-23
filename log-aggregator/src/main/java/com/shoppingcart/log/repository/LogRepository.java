package com.shoppingcart.log.repository;

import com.shoppingcart.log.model.LogEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LogRepository extends JpaRepository<LogEntry, Long> {
    List<LogEntry> findByServiceName(String serviceName);
    List<LogEntry> findByLevel(String level);
}

