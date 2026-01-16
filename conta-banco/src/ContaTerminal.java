import java.util.Scanner;
public class ContaTerminal {

    public static void main(String[] args) throws Exception {
       //TODO: conhecer e importar a classe Scanner

       //exibir as mensagens para o usuário

       // obter pela Scanner os valores digitados no terminal

       //exibir a mensagem final/conta criada

       Scanner sc = new Scanner(System.in);


       //ler número da conta
       System.out.println("Por favor, digite o número da Conta!");
       int numero = sc.nextInt();
       sc.nextLine(); 

       //ler agência
       System.out.println("Por favor, digite o número da Agência!");
       String agencia = sc.nextLine();

       //ler nome do cliente
       System.out.println("Por favor, digite o Nome do Cliente!");
       String nomeCliente = sc.nextLine();

       //ler o saldo
       System.out.println("Por favor, digite o saldo da conta!");
       double saldo = sc.nextDouble();

       //exibir mensagem final
      System.out.println(
    "Olá " + nomeCliente 
    + ", obrigado por criar uma conta em nosso banco, sua agência é " 
    + agencia 
    + ", conta " + numero 
    + " e seu saldo " + saldo + " já está disponível para saque"
);

       sc.close();




       
    }
}
