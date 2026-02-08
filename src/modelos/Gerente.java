package modelos;


import java.util.Date;

public class Gerente extends Funcionario {

    // Gerente não tem atributos extras no diagrama, então o construtor é simples
    public Gerente(String nome, Date nascimento, String cpf, Endereco endereco) {
        super(nome, nascimento, cpf, endereco);
    }

    public void getSalario() {
        System.out.println("Salário Gerente: R$ 10.000,00");
    }
}