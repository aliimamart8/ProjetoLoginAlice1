package ProjetoLoginAlice1.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import ProjetoLoginAlice1.Entity.Estoque;
import ProjetoLoginAlice1.Repository.EstoqueRepository;

@Service
	public class EstoqueService {
	final private EstoqueRepository estoqueRepository;

	public EstoqueService(EstoqueRepository estoqueRepository) {
	this.estoqueRepository = estoqueRepository;
	}

	public Estoque buscarEstoquePorId(Long id) {
	Optional<Estoque> turma = estoqueRepository.findById(id);
	return turma.orElse(null);
	}
	public List<Estoque> buscarTodosEstoque(){
	return estoqueRepository.findAll();
	}


	public Estoque salvarEstoque(Estoque atEstoque) {
	return estoqueRepository.save(atEstoque);
	}

	public Estoque alterarEstoque(Long id, Estoque alterarA) {
	Optional<Estoque> existeEstoque = estoqueRepository.findById(id);
	if (existeEstoque.isPresent()) {
	Estoque estoque = existeEstoque.get();
	BeanUtils.copyProperties(alterarA, estoque, "id");
	return estoqueRepository.save(estoque);
	}
	return null;
	}

	public Boolean apagarEstoque(Long id) {
	Optional<Estoque> exeEstoque = estoqueRepository.findById(id);
	if (exeEstoque.isPresent()) {
	estoqueRepository.deleteById(id);
	return true;
	}
	return false;

	}
	}


