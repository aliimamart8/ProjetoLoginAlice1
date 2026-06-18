package ProjetoLoginAlice1.Entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "produtos")
public class Produtos {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;

		@NotBlank(message = "Campo Obrigatório")
		private String descricao;

		@NotBlank(message = "Campo Obrigatório")
		private String nome;

		@NotNull
		private Double preco;

		@NotBlank(message = "Campo Obrigatório")
		private String url;
		
	    @OneToOne(mappedBy = "produto", cascade = CascadeType.ALL)
	    private Estoque estoque;

	}



