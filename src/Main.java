import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        List<String> extratoGlobal = new ArrayList<String>();
        Corrente cc = new Corrente("Pedro", 500);
        Poupanca cp = new Poupanca("Pedro", 9000);

        boolean sistemaLigado = true;

        while (sistemaLigado) { // MENU PRINCIPAL
            Conta contaAtiva = null;

            try {
                System.out.println("\n=== BEM-VINDO AO BANCO VB ===");
                System.out.println("1- Corrente | 2- Poupança | 3- Extrato Global | 4- Sair");
                System.out.print("Digite sua opção:");
                int escolha = leitura.nextInt();

                if (escolha == 1) {
                    contaAtiva = cc;
                } else if (escolha == 2) {
                    contaAtiva = cp;
                } else if (escolha == 3) {
                    System.out.println("\n------- EXTRATO GLOBAL -------");
                    if (extratoGlobal.isEmpty()) {
                        System.out.println("Nenhuma transação realizada");
                    } else {
                        for (String registro : extratoGlobal) {
                            System.out.println(registro);
                        }
                        System.out.println("---------------------------------");
                        System.out.println("Saldo Corrente: R$ " + cc.getSaldo());
                        System.out.println("Saldo Poupança: R$ " + cp.getSaldo());
                    }
                    continue; // Volta para o início do menu principal

                } else if (escolha == 4) {
                    sistemaLigado = false;
                    continue;
                } else {
                    System.out.println("Opção inválida!");
                    continue;
                }
            } catch (Exception e) {
                System.out.println("❌ ERRO: No menu principal, digite apenas números.");
                leitura.nextLine();
                continue;
            }

            // MENU SECUNDARIO
            int opcaoMenu = 0;
            while (opcaoMenu != 5) {
                try {
                    System.out.println("\n--- MENU " + contaAtiva.getTipoDeConta().toUpperCase() + " ---");
                    System.out.println("1- Saldo | 2- Depositar | 3- Sacar | 4- Histórico de Transações | 5- Voltar");
                    System.out.print("Digite sua opção:");
                    opcaoMenu = leitura.nextInt();

                    switch (opcaoMenu) {
                        case 1:
                            System.out.println("Saldo: " + contaAtiva.getSaldo());
                            break;
                        case 2:
                            System.out.print("Valor que deseja depositar: ");
                            double valorDepositado = leitura.nextDouble();
                            contaAtiva.depositar(valorDepositado);
                            System.out.println("Depositado realizado com sucesso!");
                            //adicionar ao extrato global
                            extratoGlobal.add("Depósito realizado na " + contaAtiva.getTipoDeConta() + " no valor de: R$" + valorDepositado);

                            break;
                        case 3:
                            System.out.print("Valor que deseja sacar: ");
                            double valorSacado = leitura.nextDouble();
                            if (contaAtiva.sacar(valorSacado)) {
                                extratoGlobal.add("Saque realizado no valor de: R$" + valorSacado + " na " + contaAtiva.getTipoDeConta());
                                System.out.println("Saque realizado com sucesso!");
                            } else {
                                System.out.println("Saldo insuficiente!");
                            }
                            break;
                        case 4:
                            contaAtiva.mostrarExtrato();
                            break;
                        case 5:
                            System.out.println("Saindo da conta...");
                            break;
                        default:
                            System.out.println("Opção inválida!");
                    }

                } catch (Exception erro) {
                    System.out.println("ERRO: Opção inválida! Digite apenas os números do menu.");
                    leitura.nextLine(); // Limpa o que travou o Scanner
                    opcaoMenu = 0; // Garante que o loop continue
                }
            }
        }

        System.out.println("------ OBRIGADO POR USAR O BANCO BV ------");

    }
}