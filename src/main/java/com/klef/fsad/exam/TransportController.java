package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transport")
public class TransportController {

    @Autowired
    private TransportService service;

    @PostMapping("/add")
    public Transport addTransport(@RequestBody Transport transport) {
        return service.addTransport(transport);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable String id) {
        service.deleteTransport(id);
        return "Transport deleted successfully";
    }
}