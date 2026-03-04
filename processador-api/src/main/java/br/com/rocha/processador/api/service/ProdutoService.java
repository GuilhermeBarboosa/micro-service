package br.com.rocha.processador.api.service;

import br.com.rocha.processador.api.entity.ItemPedido;
import br.com.rocha.processador.api.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public void save(List<ItemPedido> itens) {

        itens.forEach(item -> {
            produtoRepository.save(item.getProduto());
        });

    }
}
