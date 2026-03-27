import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class PessoaTest {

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
}
