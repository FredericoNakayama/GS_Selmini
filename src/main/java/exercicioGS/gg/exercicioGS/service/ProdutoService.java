package exercicioGS.gg.exercicioGS.service;

import exercicioGS.gg.exercicioGS.domain.Produto;
import exercicioGS.gg.exercicioGS.web.dto.ProdutoDTO;
import exercicioGS.gg.exercicioGS.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto criarProduto(ProdutoDTO produtoDTO){
        Produto produto = new Produto();
        produto.setNome(produtoDTO.getNome());
        produto.setPreco(produtoDTO.getPreco());
        produto.setEstoque(produtoDTO.getEstoque());
        return produtoRepository.save(produto);
    }

    public List<Produto> listarTodosProdutos(){
        return produtoRepository.findAll();
    }

    public Produto porId(Long id){
        return produtoRepository.findById(id).orElse(null);
    }
}
