import java.util.List;
import java.util.stream.Collectors;

public final class PessoaService {
    private PessoaService() {
    }

    public static List<Pessoa> filtrarMulheres(List<Pessoa> pessoas) {
        return pessoas.stream()
            .filter(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"))
            .collect(Collectors.toList());
    }
}
