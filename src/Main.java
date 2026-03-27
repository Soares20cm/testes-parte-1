import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Pessoa> todasAsPessoas = new ArrayList<>();

        System.out.println("Digite os nomes e sexos (Ex: Maria-Feminino, Joao-Masculino).");
        System.out.println("Separe as pessoas por virgula:");

        String entradaCompleta = scanner.nextLine();
        String[] registros = entradaCompleta.split(",");

        try {
            for (String registro : registros) {
                todasAsPessoas.add(new Pessoa(registro));
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        List<Pessoa> apenasMulheres = todasAsPessoas.stream()
            .filter(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"))
            .collect(Collectors.toList());

        System.out.println();
        System.out.println("--- Lista de Mulheres ---");

        if (apenasMulheres.isEmpty()) {
            System.out.println("Nenhuma mulher encontrada.");
            return;
        }

        apenasMulheres.forEach(System.out::println);
    }
}
