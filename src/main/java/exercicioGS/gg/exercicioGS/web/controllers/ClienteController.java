package exercicioGS.gg.exercicioGS.web.controllers;

import exercicioGS.gg.exercicioGS.domain.Cliente;
import exercicioGS.gg.exercicioGS.repository.ClienteRepository;
import exercicioGS.gg.exercicioGS.service.ClienteService;
import exercicioGS.gg.exercicioGS.web.dto.ClienteDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente criarCliente(@RequestBody ClienteDTO clienteDTO) {
        return clienteService.criarCliente(clienteDTO);
    }

    @GetMapping
    public List<Cliente> listarTodosCliente() {
        return clienteService.listarTodosClientes();
    }

    @GetMapping("/{id}")
    public Cliente buscarClientePorId(@PathVariable Long id) {
        return clienteService.porId(id);
    }
}
