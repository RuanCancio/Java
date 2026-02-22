package MyProjects.Project01_Bank;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Bank> bankArrayList = new ArrayList<>();
        boolean running = true;

        System.out.println("Digite o seu Nome!");
        String nome = scan.nextLine();

        System.out.println("Agora digite o seu saldo!");
        double saldo = scan.nextDouble();
        scan.nextLine();

        Bank newUsuario = new Bank(nome, saldo);
        bankArrayList.add(newUsuario);


        while (running) {

            menu();
            int resMenu = scan.nextInt();
            scan.nextLine();

            switch (resMenu) {
                case 1:
                    bankInterface();
                    int resMain = scan.nextInt();
                    scan.nextLine();

                    switch (resMain) {
                        case 1:
                            newUsuario.getSaldo();
                            break;
                        case 2:
                            System.out.println("Quanto você quer depositar?");
                            double deposito = scan.nextDouble();
                            newUsuario.Depositar(deposito);
                            break;

                        case 3:
                            System.out.println("Quanto você quer Sacar?");
                            double saque = scan.nextDouble();
                            newUsuario.Sacar(saque);
                            break;

                        case 4:
                            System.out.println("Você saiu do banco!");
                            running = false;
                            break;

                        default:
                            System.out.println("Valor invalido!");
                            break;

                    }
                    break;

                case 2:
                    System.out.println("Insira os dados!");
                    System.out.println("Nome:");
                    String newName = scan.nextLine();
                    System.out.println("Saldo:");
                    double newSaldo = scan.nextDouble();
                    Bank newUser = new Bank(newName, newSaldo);
                    bankArrayList.add(newUser);
                    break;

                case 3:
                    System.out.println("Total de contas: " + bankArrayList.size());
                    System.out.println("Aqui está todas as contas cadastradas até o momento:");
                    System.out.println("=========================================================================");
                   bankArrayList.forEach(a -> System.out.println(a.Users()));
                    System.out.println("=========================================================================");
                    break;
            }



        }


    }

    public static void menu() {
        System.out.println("======== Bem-Vindo Usuário Administrador ========");
        System.out.println("O que você quer fazer?");
        System.out.println("1 - Ver Menu!");
        System.out.println("2 - Criar novo Usuário!");
        System.out.println("3 - Ver contas cadastradas!");
    }

    public static void bankInterface() {
        System.out.println("============ Bank ============");
        System.out.println("O que você quer fazer?");
        System.out.println("1 - Ver Saldo!");
        System.out.println("2 - Fazer um deposito!");
        System.out.println("3 - Fazer um Saque!");
        System.out.println("4 - Sair");
    }
}


