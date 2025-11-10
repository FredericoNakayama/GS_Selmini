package exercicioGS.gg.exercicioGS.web.controllers;

import exercicioGS.gg.exercicioGS.domain.Produto;
import exercicioGS.gg.exercicioGS.service.ProdutoService;
import exercicioGS.gg.exercicioGS.web.dto.ProdutoDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public Produto criarProduto(@RequestBody ProdutoDTO produtoDTO){
        return produtoService.criarProduto(produtoDTO);
    }

    @GetMapping
    public List<Produto> listarTodosProdutos(){
        return produtoService.listarTodosProdutos();
    }

    @GetMapping("/{id}")
    public Produto buscarProdutoPorId(Long id){
        return produtoService.porId(id);
    }
}
