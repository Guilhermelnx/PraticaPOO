package modelos;
import java.util.Date;


// AQUI ESTAVA O ERRO: Faltava o "extends Funcionario"
public class Vendedor extends Funcionario {

    private EquipeVenda equipe;

    public Vendedor(String nome, Date nascimento, String cpf, Endereco endereco, EquipeVenda equipe) {
        // Envia os dados comuns para o pai (Funcionario)
        super(nome, nascimento, cpf, endereco);

        // Guarda o dado específico do filho (Vendedor)
        this.equipe = equipe;
    }

    public float getSalario() {
        return 3000.0f; // Exemplo
    }
}