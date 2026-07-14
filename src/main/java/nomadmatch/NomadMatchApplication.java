package nomadmatch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class NomadMatchApplication {
    public static void main(String[] args)
    {
        SpringApplication.run(NomadMatchApplication.class, args);

//        Conta conta1 = new ContaCorrente("abc",90);
//        Conta conta2 = new ContaPoupanca("def",100);
//
//        conta2.depositar(10);
//        conta2.levantar(20);
//        System.out.println(conta2.getSaldo());

//        Livro livro1 = new Livro(5);
//        Electronico microOndas = new Electronico(4);
//        Roupa camisa = new Roupa(15);
//
//
//        List<Descontavel> produtos  = new ArrayList<>();
//        produtos.add(livro1);
//        produtos.add(microOndas);
//        produtos.add(camisa);
//
//        double total =0;
//
//        for( Descontavel produto: produtos){
//            total += produto.calcularPrecoFinal();
//        }
//        System.out.println(total);

//        Programador programador = new Programador(50,"ze",10);
//        Gestor gestor = new Gestor(40, "quim");
//        Estagiario estagiario = new Estagiario(30, "zeca");
//
//        List<Funcionario> funcionarios = new ArrayList<>();
//        funcionarios.add(programador);
//        funcionarios.add(gestor);
//        funcionarios.add(estagiario);
//
//        for( Funcionario func :  funcionarios){
//            func.display();
//        }

//        Biblioteca biblioteca = new Biblioteca();
//
//        Livro livro1 = new Livro(5,"livro1");
//        Livro livro2 = new Livro(10,"livro2");
//
//        biblioteca.adicionarLivro(livro1);
//        biblioteca.adicionarLivro(livro2);
//
//
//   Optional<Livro> resultado = biblioteca.procurarPorTitulo("livro3");
//
//   if(resultado.isPresent()){
//       System.out.println(resultado.get().getTitulo());
//   } else {
//       System.out.println("Titulo nao encontrado");
//   }

//  Notificador push = new PushNotificador();
//
//  ServicoPedido pedido = new ServicoPedido(push);
//
////sms.enviar("Ola");
//  pedido.confirmarPedido();

    }
}
