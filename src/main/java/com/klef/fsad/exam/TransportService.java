package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportService {

    @Autowired
    private TransportRepository repository;

    public Transport addTransport(Transport transport) {
        if (transport.getTransportId() == null || transport.getTransportId().isEmpty()) {
            throw new IllegalArgumentException("Transport ID must be provided");
        }
        return repository.save(transport);
    }

    public void deleteTransport(String id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Transport not found");
        }
        repository.deleteById(id);
    }
}