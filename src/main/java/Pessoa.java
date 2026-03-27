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

        if (nome.isEmpty() || sexo.isEmpty()) {
            throw new IllegalArgumentException(
                "Entrada invalida: nome e sexo devem ser preenchidos."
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
}
