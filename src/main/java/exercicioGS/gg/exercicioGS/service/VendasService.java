package exercicioGS.gg.exercicioGS.service;

import exercicioGS.gg.exercicioGS.domain.Cliente;
import exercicioGS.gg.exercicioGS.domain.Produto;
import exercicioGS.gg.exercicioGS.domain.Vendas;
import exercicioGS.gg.exercicioGS.web.dto.VendasDTO;
import exercicioGS.gg.exercicioGS.repository.ClienteRepository;
import exercicioGS.gg.exercicioGS.repository.ProdutoRepository;
import exercicioGS.gg.exercicioGS.repository.VendasRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VendasService {
    private final VendasRepository vendasRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public VendasService(ClienteRepository clienteRepository, ProdutoRepository produtoRepository, VendasRepository vendasRepository) {
        this.vendasRepository = vendasRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Vendas criarVenda(VendasDTO vendasDTO) {
        Cliente cliente = clienteRepository.findById(vendasDTO.getIdCliente().getId()).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        Produto produto = produtoRepository.findById(vendasDTO.getIdProduto().getId()).orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        Integer quantidadeVendida = vendasDTO.getQuantidade();

        if (produto.getEstoque() < quantidadeVendida) {
            throw new IllegalStateException("Estoque insuficiente");
        }

        Vendas venda = new Vendas();
        venda.setCliente(cliente);
        venda.setProduto(produto);
        venda.setQuantidade(quantidadeVendida);

        Double precoAtual = produto.getPreco();
        venda.setPrecoUnitario(precoAtual);

        Double totalCalculado = precoAtual * quantidadeVendida;
        venda.setTotal(totalCalculado);

        venda.setDataVenda(LocalDate.now());

        produto.setEstoque(produto.getEstoque() - quantidadeVendida);
        produtoRepository.save(produto);

        return vendasRepository.save(venda);
    }

    public List<Vendas> listarVendas() {
        return vendasRepository.findAll();
    }

    public List<Vendas> listarVendasCliente(Long clienteId) {
        return vendasRepository.findByClienteId(clienteId);
    }

    public List<Vendas> listarVendasProduto(Long produtoId) {
        return vendasRepository.findByProdutoId(produtoId);
    }
}
