import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class PessoaTest {
    private PessoaService service;

    @BeforeEach
    public void setUp() {
        service = new PessoaService();
    }

    @Test
    public void testListaSomenteMulheres() {
        List<Pessoa> listaOriginal = List.of(
            new Pessoa("Maria-Feminino"),
            new Pessoa("Ana-Feminino"),
            new Pessoa("Joao-Masculino"),
            new Pessoa("Bruna-Feminino")
        );

        List<Pessoa> listaMulheres = PessoaService.filtrarMulheres(listaOriginal);

        boolean todasSaoMulheres = listaMulheres.stream()
            .allMatch(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"));

        Assertions.assertTrue(
            todasSaoMulheres,
            "A lista deve conter apenas pessoas do sexo feminino."
        );
        Assertions.assertFalse(listaMulheres.isEmpty());
        Assertions.assertEquals(3, listaMulheres.size());
    }

    @Test
    public void deveSalvarPessoa() {
        Pessoa pessoa = new Pessoa("Maria", "Feminino");

        String mensagem = service.salvar(pessoa);

        Assertions.assertEquals("Pessoa cadastrada com sucesso.", mensagem);
        Assertions.assertEquals(pessoa, service.buscarPorNome("Maria"));
    }

    @Test
    public void deveBuscarPessoaPorNome() {
        Pessoa pessoa = new Pessoa("Ana", "Feminino");
        service.salvar(pessoa);

        Pessoa pessoaEncontrada = service.buscarPorNome("Ana");

        Assertions.assertNotNull(pessoaEncontrada);
        Assertions.assertEquals("Ana", pessoaEncontrada.getNome());
        Assertions.assertEquals("Feminino", pessoaEncontrada.getSexo());
    }

    @Test
    public void deveAlterarPessoa() {
        service.salvar(new Pessoa("Joao", "Masculino"));
        Pessoa pessoaAtualizada = new Pessoa("Joao", "Feminino");

        service.alterar(pessoaAtualizada);

        Pessoa pessoaEncontrada = service.buscarPorNome("Joao");
        Assertions.assertNotNull(pessoaEncontrada);
        Assertions.assertEquals("Feminino", pessoaEncontrada.getSexo());
    }

    @Test
    public void deveExcluirPessoa() {
        service.salvar(new Pessoa("Bruna", "Feminino"));

        service.excluir("Bruna");

        Assertions.assertNull(service.buscarPorNome("Bruna"));
    }

    @Test
    public void deveFiltrarMulheresSalvasNoServico() {
        service.salvar(new Pessoa("Maria", "Feminino"));
        service.salvar(new Pessoa("Carlos", "Masculino"));
        service.salvar(new Pessoa("Ana", "Feminino"));

        List<Pessoa> listaMulheres = service.filtrarMulheres(new ArrayList<>(service.listar()));

        Assertions.assertEquals(2, listaMulheres.size());
        Assertions.assertTrue(
            listaMulheres.stream().allMatch(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"))
        );
    }
}
