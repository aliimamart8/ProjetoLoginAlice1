package ProjetoLoginAlice1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ProjetoLoginAlice1.Entity.Estoque;

@Repository
public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

}
