package exercicioGS.gg.exercicioGS.service;

import exercicioGS.gg.exercicioGS.domain.Cliente;
import exercicioGS.gg.exercicioGS.web.dto.ClienteDTO;
import exercicioGS.gg.exercicioGS.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ClienteService {
    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente criarCliente(ClienteDTO clienteDTO) {
        Cliente cliente = new Cliente();
        cliente.setNome(clienteDTO.getNome());
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setTelefone(clienteDTO.getTelefone());
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodosClientes() {
        return clienteRepository.findAll();
    }

    public Cliente porId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }
}
