package ProjetoLoginAlice1.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ProjetoLoginAlice1.Entity.Produtos;
import ProjetoLoginAlice1.Service.ProdutosService;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

	@Autowired
	private ProdutosService usuarioService;

	public ProdutosController(ProdutosService usuarioService) {
		this.usuarioService = usuarioService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produtos> buscarUsuarioId(@PathVariable Long id) {
		Produtos usuario = usuarioService.buscarUsuariosPorId(id);

		if (usuario != null) {
			return ResponseEntity.ok(usuario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Produtos>> buscarTodosUsuarios() {
		List<Produtos> usuarios = usuarioService.buscarTodosUsuarios();
		return ResponseEntity.ok(usuarios);
	}

	@PostMapping("/")
	public ResponseEntity<Produtos> salvaProduto(@RequestBody Produtos usuarios) {
		Produtos saveUsuarios = usuarioService.salvarUsuario(usuarios);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveUsuarios);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Produtos> alteraUsuarios(@PathVariable Long id, @RequestBody Produtos usuarios) {
		Produtos atualizaUsuarios = usuarioService.atualizarUsuario(id, usuarios);

		if (atualizaUsuarios != null) {
			return ResponseEntity.ok(atualizaUsuarios);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Produtos> apagarUsuario(@PathVariable Long id) {
		boolean apagarUsuario = usuarioService.apagarUsuario(id);

		if (apagarUsuario) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
