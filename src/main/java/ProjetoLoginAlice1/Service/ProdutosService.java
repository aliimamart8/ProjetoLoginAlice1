package ProjetoLoginAlice1.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import ProjetoLoginAlice1.Entity.Produtos;
import ProjetoLoginAlice1.Repository.ProdutosRepository;

@Service
public class ProdutosService {

	final private ProdutosRepository produtosRepository;

	public ProdutosService(ProdutosRepository produtosRepository) {
		this.produtosRepository = produtosRepository;
	}

	public List<Produtos> buscarTodosUsuarios() {
		return produtosRepository.findAll();
	}

	public Produtos buscarUsuariosPorId(Long id) {
		Optional<Produtos> produtos = produtosRepository.findById(id);
		return produtos.orElse(null);
	}

	public Produtos salvarUsuario(Produtos produtos) {
		return produtosRepository.save(produtos);
	}

	public Produtos atualizarUsuario(Long id, Produtos produtos) {
		Optional<Produtos> exeProdutos = produtosRepository.findById(id);

		if (exeProdutos.isPresent()) {
			produtos.setId(id);
			return produtosRepository.save(produtos);
		} else {
			return null;
		}
	}

	public Boolean apagarUsuario(Long id) {
		Optional<Produtos> exeProdutos = produtosRepository.findById(id);

		if (exeProdutos.isPresent()) {
			produtosRepository.deleteById(id);
			return true;
		}

		return false;
	}
}
