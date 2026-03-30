import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PessoaService service = new PessoaService();
        boolean executando = true;

        while (executando) {
            exibirMenu();
            String opcao = scanner.nextLine().trim();

            try {
                switch (opcao) {
                    case "1" -> cadastrarPessoa(scanner, service);
                    case "2" -> buscarPessoa(scanner, service);
                    case "3" -> alterarPessoa(scanner, service);
                    case "4" -> excluirPessoa(scanner, service);
                    case "5" -> listarTodas(service);
                    case "6" -> listarMulheres(service);
                    case "0" -> executando = false;
                    default -> System.out.println("Opcao invalida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("=== CRUD de Pessoas ===");
        System.out.println("1 - Cadastrar pessoa");
        System.out.println("2 - Buscar pessoa por nome");
        System.out.println("3 - Alterar sexo da pessoa");
        System.out.println("4 - Excluir pessoa");
        System.out.println("5 - Listar todas as pessoas");
        System.out.println("6 - Listar somente mulheres");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    private static void cadastrarPessoa(Scanner scanner, PessoaService service) {
        Pessoa pessoa = lerPessoa(scanner);
        System.out.println(service.salvar(pessoa));
    }

    private static void buscarPessoa(Scanner scanner, PessoaService service) {
        System.out.print("Digite o nome da pessoa: ");
        String nome = scanner.nextLine().trim();

        Pessoa pessoa = service.buscarPorNome(nome);
        if (pessoa == null) {
            System.out.println("Pessoa nao encontrada.");
            return;
        }

        System.out.println("Pessoa encontrada: " + pessoa);
    }

    private static void alterarPessoa(Scanner scanner, PessoaService service) {
        System.out.print("Digite o nome da pessoa: ");
        String nome = scanner.nextLine().trim();
        System.out.print("Digite o novo sexo (Feminino ou Masculino): ");
        String sexo = scanner.nextLine().trim();

        service.alterar(new Pessoa(nome, sexo));
        System.out.println("Pessoa alterada com sucesso.");
    }

    private static void excluirPessoa(Scanner scanner, PessoaService service) {
        System.out.print("Digite o nome da pessoa: ");
        String nome = scanner.nextLine().trim();

        service.excluir(nome);
        System.out.println("Pessoa excluida com sucesso.");
    }

    private static void listarTodas(PessoaService service) {
        List<Pessoa> pessoas = service.listar();
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
            return;
        }

        System.out.println("--- Lista de Pessoas ---");
        pessoas.forEach(System.out::println);
    }

    private static void listarMulheres(PessoaService service) {
        List<Pessoa> apenasMulheres = PessoaService.filtrarMulheres(new ArrayList<>(service.listar()));
        System.out.println();
        System.out.println("--- Lista de Mulheres ---");

        if (apenasMulheres.isEmpty()) {
            System.out.println("Nenhuma mulher encontrada.");
            return;
        }

        apenasMulheres.forEach(System.out::println);
    }

    private static Pessoa lerPessoa(Scanner scanner) {
        System.out.print("Digite o nome da pessoa: ");
        String nome = scanner.nextLine().trim();
        System.out.print("Digite o sexo (Feminino ou Masculino): ");
        String sexo = scanner.nextLine().trim();
        return new Pessoa(nome, sexo);
    }
}
