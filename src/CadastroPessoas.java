import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;

/**
 * Demonstração de como equals() e hashCode() afetam o comportamento
 * de um HashSet, evitando o cadastro de pessoas duplicadas
 * (mesmo nome + mesma idade).
 */
public class CadastroPessoas {

    public static void main(String[] args) {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        // 3. Cria o HashSet e adiciona instâncias de Pessoa, incluindo dados repetidos
        HashSet<Pessoa> pessoas = new HashSet<>();

        pessoas.add(new Pessoa("Ana Silva", 28));
        pessoas.add(new Pessoa("Bruno Costa", 35));
        pessoas.add(new Pessoa("Ana Silva", 28));   // duplicado exato
        pessoas.add(new Pessoa("Carla Souza", 22));
        pessoas.add(new Pessoa("Bruno Costa", 35)); // duplicado exato
        pessoas.add(new Pessoa("ana silva", 28));   // duplicado (nome com case diferente)
        pessoas.add(new Pessoa("Carla Souza", 23)); // mesmo nome, idade diferente: NÃO é duplicado

        // 4. Mostra quantas pessoas ficaram no conjunto final e imprime os dados
        System.out.println("===== Pessoas cadastradas no HashSet =====");
        System.out.println("Total de pessoas inseridas (tentativas): 7");
        System.out.println("Total de pessoas únicas no conjunto final: " + pessoas.size());
        System.out.println();

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa.toString());
        }

        // 5. Explicação do resultado
        System.out.println("\n===== Explicação do resultado =====");
        System.out.println(
                "Foram feitas 7 tentativas de adicionar pessoas ao HashSet, mas o conjunto\n" +
                        "final ficou com apenas " + pessoas.size() + " pessoas. Isso aconteceu porque o HashSet\n" +
                        "nunca permite elementos duplicados, e a definição de \"duplicado\" depende\n" +
                        "diretamente dos métodos equals() e hashCode() que sobrescrevemos na classe\n" +
                        "Pessoa.\n\n" +
                        "Como implementamos equals() e hashCode() considerando apenas o nome\n" +
                        "(ignorando maiúsculas/minúsculas) e a idade, o HashSet passou a tratar\n" +
                        "\"Ana Silva, 28\" e \"ana silva, 28\" como a MESMA pessoa, mesmo sendo objetos\n" +
                        "diferentes na memória. Por isso, as tentativas de inserir \"Ana Silva, 28\"\n" +
                        "(duplicado exato) e \"ana silva, 28\" (case diferente) foram ignoradas, e o\n" +
                        "mesmo aconteceu com a segunda tentativa de \"Bruno Costa, 35\".\n\n" +
                        "Já \"Carla Souza, 22\" e \"Carla Souza, 23\" foram mantidas separadamente,\n" +
                        "porque têm o mesmo nome mas idades diferentes — e nossa regra de igualdade\n" +
                        "exige que AMBOS os campos (nome e idade) sejam iguais para considerar duas\n" +
                        "pessoas como duplicadas.\n\n" +
                        "Esse é o contrato fundamental entre equals() e hashCode() no Java: sempre\n" +
                        "que dois objetos são considerados iguais pelo equals(), eles precisam\n" +
                        "obrigatoriamente retornar o mesmo hashCode(). O HashSet usa o hashCode()\n" +
                        "para decidir rapidamente em qual \"posição\" (bucket) verificar se já existe\n" +
                        "um elemento igual, e só então confirma com o equals() se de fato são o\n" +
                        "mesmo dado. Sem sobrescrever esses dois métodos, o Java usaria a\n" +
                        "implementação padrão (que compara apenas a referência de memória), e\n" +
                        "todas as 7 pessoas teriam sido inseridas como \"diferentes\", mesmo as que\n" +
                        "representavam a mesma pessoa na prática."
        );
    }
}
