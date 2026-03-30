import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PessoaService {
    private final List<Pessoa> pessoas = new ArrayList<>();

    public String salvar(Pessoa pessoa) {
        if (buscarPorNome(pessoa.getNome()) != null) {
            throw new IllegalArgumentException("Pessoa ja cadastrada.");
        }
        pessoas.add(pessoa);
        return "Pessoa cadastrada com sucesso.";
    }

    public Pessoa buscarPorNome(String nome) {
        return pessoas.stream()
            .filter(pessoa -> pessoa.getNome().equalsIgnoreCase(nome))
            .findFirst()
            .orElse(null);
    }

    public void excluir(String nome) {
        Pessoa pessoa = buscarPorNome(nome);
        if (pessoa == null) {
            throw new IllegalArgumentException("Pessoa nao encontrada.");
        }
        pessoas.remove(pessoa);
    }

    public void alterar(Pessoa pessoaAtualizada) {
        Pessoa pessoaExistente = buscarPorNome(pessoaAtualizada.getNome());
        if (pessoaExistente == null) {
            throw new IllegalArgumentException("Pessoa nao encontrada.");
        }

        pessoas.remove(pessoaExistente);
        pessoas.add(pessoaAtualizada);
    }

    public List<Pessoa> listar() {
        return new ArrayList<>(pessoas);
    }

    public static List<Pessoa> filtrarMulheres(List<Pessoa> pessoas) {
        return pessoas.stream()
            .filter(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"))
            .collect(Collectors.toList());
    }
}
