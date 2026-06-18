package ProjetoLoginAlice1.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import ProjetoLoginAlice1.Entity.Login;
import ProjetoLoginAlice1.Repository.LoginRepository;

@Service
public class LoginService {

	final private LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}

	public List<Login> buscarTodosLogins() {
		return loginRepository.findAll();
	}

	public Login buscarLoginsPorId(Long id) {
		Optional<Login> login = loginRepository.findById(id);
		return login.orElse(null);
	}

	public Login salvarLogin(Login login) {
		return loginRepository.save(login);
	}

	public Login atualizarLogin(Long id, Login login) {
		Optional<Login> exeLogin = loginRepository.findById(id);

		if (exeLogin.isPresent()) {
			login.setId(id);
			return loginRepository.save(login);
		} else {
			return null;
		}
	}

	public Boolean apagarLogin(Long id) {
		Optional<Login> exeLogin = loginRepository.findById(id);

		if (exeLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}

		return false;
	}

	public Login authenticate(String username, String password) {
		Login user = loginRepository.findByUsername(username);

		if (user != null && user.getPassword().equals(password)) {
			return user;
		}
		return null;
	}

}