package com.LiterAlura.LiterAluraChallenge;

import com.LiterAlura.LiterAluraChallenge.dto.DadosLivro;
import com.LiterAlura.LiterAluraChallenge.dto.GutendexResponse;
import com.LiterAlura.LiterAluraChallenge.model.Autor;
import com.LiterAlura.LiterAluraChallenge.model.Livro;
import com.LiterAlura.LiterAluraChallenge.repository.AutorRepository;
import com.LiterAlura.LiterAluraChallenge.repository.LivroRepository;
import com.LiterAlura.LiterAluraChallenge.service.ConsumoApiService;
import com.LiterAlura.LiterAluraChallenge.service.ConverteDadosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class LiterAluraChallengeApplication implements CommandLineRunner {

	private final String ENDERECO_API = "https://gutendex.com/books/?search=";
	private final Scanner scanner = new Scanner(System.in);

	@Autowired
	private LivroRepository livroRepository;
	@Autowired
	private AutorRepository autorRepository;
	@Autowired
	private ConsumoApiService consumoApi;
	@Autowired
	private ConverteDadosService converteDados;

	public static void main(String[] args) {
		SpringApplication.run(LiterAluraChallengeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		int opcao = -1;
		while (opcao != 0) {
			exibirMenu();
			try {
				opcao = scanner.nextInt();
				scanner.nextLine();

				switch (opcao) {
					case 1:
						buscarLivroPeloTitulo();
						break;
					case 2:
						listarLivrosRegistrados();
						break;
					case 3:
						listarAutoresRegistrados();
						break;
					case 4:
						listarAutoresVivosEmDeterminadoAno();
						break;
					case 5:
						listarLivrosEmDeterminadoIdioma();
						break;
					case 6:
						exibirQuantidadeDeLivrosPorIdioma();
						break;
					case 0:
						System.out.println("\nObrigado por usar o LiterAlura! Encerrando...");
						break;
					default:
						System.out.println("\nOpção inválida. Tente novamente.");
				}
			} catch (InputMismatchException e) {
				System.out.println("\nEntrada inválida. Por favor, digite um número inteiro.");
				scanner.nextLine();
			}
		}
	}

	private void exibirMenu() {
		System.out.println("""
                \n--- LiterAlura ---
                Escolha o número da sua opção:
                1- Buscar livro pelo título
                2- Listar livros registrados
                3- Listar autores registrados
                4- Listar autores vivos em um determinado ano
                5- Listar livros em um determinado idioma
                6- Exibir quantidade de livros por idioma
                0- Sair
                """);
		System.out.print("Sua opção: ");
	}

	private void buscarLivroPeloTitulo() {
		System.out.print("Digite o nome do livro que você deseja buscar: ");
		var nomeLivro = scanner.nextLine();
		var urlBusca = ENDERECO_API + nomeLivro.replace(" ", "%20");

		System.out.println("\nBuscando na API Gutendex...");
		String json = consumoApi.obterDados(urlBusca);
		GutendexResponse dadosBusca = converteDados.converterDados(json);

		Optional<DadosLivro> livroBuscado = dadosBusca.resultados().stream().findFirst();

		if (livroBuscado.isPresent()) {
			DadosLivro dadosLivro = livroBuscado.get();

			Optional<Autor> autorExistente = autorRepository.findByNomeContainingIgnoreCase(dadosLivro.autores().get(0).nome());

			Autor autor;
			if (autorExistente.isPresent()) {
				autor = autorExistente.get();
				System.out.println("Autor já cadastrado no banco.");
			} else {
				var dadosAutor = dadosLivro.autores().get(0);
				autor = new Autor();
				autor.setNome(dadosAutor.nome());
				autor.setAnoNascimento(dadosAutor.anoNascimento());
				autor.setAnoFalecimento(dadosAutor.anoFalecimento());
				autorRepository.save(autor);
				System.out.println("Novo autor cadastrado no banco.");
			}

			Livro livro = new Livro();
			livro.setTitulo(dadosLivro.titulo());
			livro.setAutor(autor);
			livro.setIdioma(dadosLivro.idiomas().stream().findFirst().orElse("desconhecido"));
			livro.setTotalDownloads(dadosLivro.totalDownloads());

			try {
				livroRepository.save(livro);
				System.out.println("Livro salvo com sucesso!");
				System.out.println(livro);
			} catch (Exception e) {
				System.out.println("Erro ao salvar o livro: O livro '" + livro.getTitulo() + "' já pode estar cadastrado.");
			}

		} else {
			System.out.println("Nenhum livro encontrado com esse título na API.");
		}
	}

	private void listarLivrosRegistrados() {
		List<Livro> livros = livroRepository.findAll();
		if (livros.isEmpty()) {
			System.out.println("\nNenhum livro registrado no banco de dados.");
		} else {
			System.out.println("\n--- Livros Registrados ---");
			livros.forEach(System.out::println);
		}
	}

	private void listarAutoresRegistrados() {
		List<Autor> autores = autorRepository.findAll();
		if (autores.isEmpty()) {
			System.out.println("\nNenhum autor registrado no banco de dados.");
		} else {
			System.out.println("\n--- Autores Registrados ---");
			autores.forEach(System.out::println);
		}
	}

	private void listarAutoresVivosEmDeterminadoAno() {
		System.out.print("Digite o ano para buscar autores vivos: ");
		try {
			int ano = scanner.nextInt();
			scanner.nextLine();
			List<Autor> autoresVivos = autorRepository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano);

			if (autoresVivos.isEmpty()) {
				System.out.println("\nNenhum autor vivo encontrado para o ano de " + ano + ".");
			} else {
				System.out.println("\n--- Autores Vivos em " + ano + " ---");
				autoresVivos.forEach(System.out::println);
			}
		} catch (InputMismatchException e) {
			System.out.println("\nEntrada inválida. Por favor, digite um ano válido (número inteiro).");
			scanner.nextLine();
		}
	}

	private void listarLivrosEmDeterminadoIdioma() {
		System.out.print("Digite o idioma para busca (ex: es, en, fr, pt): ");
		String idioma = scanner.nextLine().toLowerCase();

		List<Livro> livrosPorIdioma = livroRepository.findByIdioma(idioma);

		if (livrosPorIdioma.isEmpty()) {
			System.out.println("\nNenhum livro encontrado para o idioma '" + idioma + "'.");
		} else {
			System.out.println("\n--- Livros no Idioma '" + idioma + "' ---");
			livrosPorIdioma.forEach(System.out::println);
		}
	}

	private void exibirQuantidadeDeLivrosPorIdioma() {
		System.out.print("Digite o idioma para saber a quantidade de livros (ex: es, en, fr, pt): ");
		String idioma = scanner.nextLine().toLowerCase();
		long quantidade = livroRepository.countByIdioma(idioma);
		System.out.println("\nExistem " + quantidade + " livro(s) no idioma '" + idioma + "' cadastrado(s) no banco.");
	}
}