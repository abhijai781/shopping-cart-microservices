package com.shoppingcart.log.service;

import com.shoppingcart.log.model.LogEntry;
import com.shoppingcart.log.repository.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LogService {

    @Autowired
    private LogRepository logRepository;

    public LogEntry createLog(LogEntry logEntry) {
        return logRepository.save(logEntry);
    }

    public List<LogEntry> getAllLogs() {
        return logRepository.findAll();
    }

    public List<LogEntry> getLogsByService(String serviceName) {
        return logRepository.findByServiceName(serviceName);
    }

    public List<LogEntry> getLogsByLevel(String level) {
        return logRepository.findByLevel(level);
    }
}

