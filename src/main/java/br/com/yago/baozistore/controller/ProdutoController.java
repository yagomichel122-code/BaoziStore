
package br.com.yago.baozistore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.yago.baozistore.model.Produto;
import br.com.yago.baozistore.repository.ProdutoRepository;

@Controller
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @GetMapping("/produtos")
    public String listarProdutos(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        return "produtos";
    }

    @PostMapping("/produtos/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/produtos";
    }

    @GetMapping("/produtos/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

        model.addAttribute("produto", produto);
        return "editar-produto";
    }

    @PostMapping("/produtos/atualizar")
    public String atualizarProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/produtos";
    }

    @PostMapping("/produtos/excluir/{id}")
    public String excluirProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/produtos";
    }

@PostMapping("/produtos/estoque/{id}")
public String movimentarEstoque(
        @PathVariable Long id,
        @RequestParam Integer quantidade,
        @RequestParam String tipo) {

    Produto produto = produtoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

    if (quantidade == null || quantidade <= 0) {
        return "redirect:/produtos?erro=quantidade";
    }

    int estoqueAtual = produto.getQuantidadeEstoque() == null
            ? 0 : produto.getQuantidadeEstoque();

    if ("entrada".equals(tipo)) {
        produto.setQuantidadeEstoque(estoqueAtual + quantidade);

    } else if ("saida".equals(tipo)) {

        if (quantidade > estoqueAtual) {
            return "redirect:/produtos?erro=estoque";
        }

        produto.setQuantidadeEstoque(estoqueAtual - quantidade);

    } else {
        return "redirect:/produtos?erro=tipo";
    }

    produtoRepository.save(produto);

    return "redirect:/produtos";
}

}
