package posto.service;

import org.springframework.stereotype.Service;
import posto.entity.Cliente;
import posto.repository.ClienteRepository;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Cliente> findAll() {
        return repository.findAll();
    }

}
