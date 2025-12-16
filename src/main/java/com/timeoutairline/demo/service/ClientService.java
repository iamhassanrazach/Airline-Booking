package com.timeoutairline.demo.service;

import com.timeoutairline.demo.model.Client;
import com.timeoutairline.demo.model.User;
import com.timeoutairline.demo.repository.ClientRepository;
import com.timeoutairline.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public Client createClientWithUser(Client client, User user) {
        User savedUser = userRepository.save(user);
        client.setIdClient(savedUser.getIdUser());
        client.setUser(savedUser);
        return clientRepository.save(client);
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }
}