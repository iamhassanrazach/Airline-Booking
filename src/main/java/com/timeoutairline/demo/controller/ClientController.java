package com.timeoutairline.demo.controller;

import com.timeoutairline.demo.model.Client;
import com.timeoutairline.demo.model.User;
import com.timeoutairline.demo.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService service;

    @GetMapping
    public List<Client> getAll() {
        return service.findAll();
    }

    @PostMapping
    public Client create(@RequestBody Map<String, Object> payload) {
        User user = new User();
        user.setFirstname((String) payload.get("firstname"));
        user.setLastname((String) payload.get("lastname"));
        user.setBirthdate(java.time.LocalDate.parse((String) payload.get("birthdate")));
        user.setEmail((String) payload.get("email"));
        user.setPhone((String) payload.get("phone"));
        user.setAddress((String) payload.get("address"));

        Client client = new Client();
        client.setNumPassport((String) payload.get("numPassport"));

        return service.createClientWithUser(client, user);
    }
}