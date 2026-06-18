package ProjetoLoginAlice1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ProjetoLoginAlice1.Entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByUsername(String username);
}
