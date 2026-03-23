package Angelo.APIbiblioteca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping("/biblioteca")
public class ApIbibliotecaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApIbibliotecaApplication.class, args);
	}
// GET - Buscar Livros
	@GetMapping
	public String listarlivros() {
		return "Lista de livros retornada com sucesso!";
	}

	// POST - Criar Livro na biblioteca
	@PostMapping
	public String criarLivros() {
		return "Livro criado com sucesso!";
	}

	// PUT - Atualizar Livro
	@PutMapping
	public String atualizarContato() {
		return "Livro atualizado com sucesso!";
	}

	// DELETE - Deletar contato
	@DeleteMapping
	public String deletarLivro() {
		return "Livro deletado com sucesso!";
	}
}
