import modelos.*;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        Estado go = new Estado("Goiás", "GO");
        Cidade Aparecida = new Cidade("Aparecida de Goiânia", go);
        Endereco end = new Endereco("Rua 132", 132, "Centro", 74937-310, Aparecida );
        EquipeVenda equipe = new EquipeVenda("Vendas Ouro");

        Vendedor v = new Vendedor("Guilherme", new Date(),"034.000.000.00", end, equipe );
        System.out.println("Vendedor Criado: " + v.getNome());
        System.out.println("Salário vendedor: "+ v.getSalario());

        Gerente g = new Gerente("Pedro", new Date(), "000.000.000.00", end);
        System.out.println("Gerente Criado: " + g.getNome());
        g.getSalario();

        List<Funcionario> listafun = new ArrayList<>();
        listafun.add(v);
        listafun.add(g);

        System.out.println("\n--- Folha de pagamento ---");
        for (Funcionario f : listafun)
        System.out.println("Nome: " + f.getNome());




    }
}