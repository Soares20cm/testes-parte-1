import java.util.Objects;

public class Pessoa {
    private final String nome;
    private final String sexo;

    public Pessoa(String entrada) {
        String[] partes = entrada.split("-");
        if (partes.length != 2) {
            throw new IllegalArgumentException(
                "Entrada invalida: use o formato Nome-Sexo."
            );
        }

        this.nome = partes[0].trim();
        this.sexo = partes[1].trim();

        validarCampos();
    }

    public Pessoa(String nome, String sexo) {
        this.nome = nome == null ? "" : nome.trim();
        this.sexo = sexo == null ? "" : sexo.trim();

        validarCampos();
    }

    private void validarCampos() {
        if (nome.isEmpty() || sexo.isEmpty()) {
            throw new IllegalArgumentException(
                "Entrada invalida: nome e sexo devem ser preenchidos."
            );
        }

        if (!sexo.equalsIgnoreCase("Feminino") && !sexo.equalsIgnoreCase("Masculino")) {
            throw new IllegalArgumentException(
                "Entrada invalida: sexo deve ser Feminino ou Masculino."
            );
        }
    }

    public String getNome() {
        return nome;
    }

    public String getSexo() {
        return sexo;
    }

    @Override
    public String toString() {
        return nome + " (" + sexo + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pessoa outraPessoa)) {
            return false;
        }
        return nome.equalsIgnoreCase(outraPessoa.nome)
            && sexo.equalsIgnoreCase(outraPessoa.sexo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(), sexo.toLowerCase());
    }
}
