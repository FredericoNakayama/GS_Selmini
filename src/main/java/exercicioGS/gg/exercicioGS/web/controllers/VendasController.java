package exercicioGS.gg.exercicioGS.web.controllers;

import exercicioGS.gg.exercicioGS.domain.Vendas;
import exercicioGS.gg.exercicioGS.service.VendasService;
import exercicioGS.gg.exercicioGS.web.dto.VendasDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendasController {
    private final VendasService vendasService;

    public VendasController(VendasService vendasService) {
        this.vendasService = vendasService;
    }

    @PostMapping
    public ResponseEntity<?> cadastrarVenda(@RequestBody VendasDTO vendasDTO) {
        try {
            Vendas novaVenda = vendasService.criarVenda(vendasDTO);
            return new ResponseEntity<>(novaVenda, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/cliente/{cliente}/vendas")
    public ResponseEntity<List<Vendas>> buscarVendasPorCliente(@PathVariable Long clienteId) {
        try {
            List<Vendas> vendas = vendasService.listarVendasCliente(clienteId);
            return ResponseEntity.ok(vendas);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping("/produto/{produto}/vendas")
    public ResponseEntity<List<Vendas>> buscarVendasPorProduto(@PathVariable Long produtoId) {
        try {
            List<Vendas> vendas = vendasService.listarVendasProduto(produtoId);
            return ResponseEntity.ok(vendas);
        }catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping("/vendas")
    public ResponseEntity<List<Vendas>> listarVendas() {
        List<Vendas> vendas = vendasService.listarVendas();
        return ResponseEntity.ok(vendas);
    }

}
