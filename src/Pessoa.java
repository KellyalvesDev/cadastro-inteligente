import java.util.Objects;

/**
 * Classe que representa uma Pessoa, com nome e idade.
 *
 * Os métodos equals() e hashCode() são sobrescritos para que duas instâncias
 * de Pessoa sejam consideradas "iguais" sempre que tiverem o mesmo nome e a
 * mesma idade — mesmo sendo objetos diferentes na memória.
 */
public class Pessoa {

    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    /**
     * Define quando duas Pessoas são consideradas iguais: quando possuem
     * o mesmo nome (ignorando maiúsculas/minúsculas) e a mesma idade.
     *
     * Esse método é o que o HashSet consulta para decidir se um novo
     * elemento já existe (é "duplicado") dentro do conjunto.
     */
    @Override
    public boolean equals(Object objeto) {

        // Mesma referência de memória: são claramente o mesmo objeto
        if (this == objeto) {
            return true;
        }

        // Se o outro objeto for nulo ou não for uma Pessoa, não são iguais
        if (objeto == null || getClass() != objeto.getClass()) {
            return false;
        }

        Pessoa outraPessoa = (Pessoa) objeto;

        // Compara nome (ignorando maiúsculas/minúsculas) e idade
        return this.idade == outraPessoa.idade
                && this.nome.equalsIgnoreCase(outraPessoa.nome);
    }

    /**
     * Gera um código hash consistente com equals(): se duas Pessoas são
     * "iguais" pelo equals(), elas DEVEM ter o mesmo hashCode(). Isso é
     * o contrato que o HashSet exige para funcionar corretamente.
     *
     * Usamos o nome em minúsculas para manter coerência com o
     * equalsIgnoreCase() usado no equals().
     */
    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(), idade);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Idade: " + idade;
    }
}

