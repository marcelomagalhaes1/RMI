import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

/**
 * Classe principal do Cliente RMI.
 * Responsável por se conectar ao servidor, obter o objeto remoto e interagir com ele.
 */
public class Cliente {
    public static void main(String[] args) {
        try {
            // 1. Obter o RMI Registry no host/porta do servidor
            // "localhost" pode ser substituído pelo IP do servidor se estiver em outra máquina.
            Registry registry = LocateRegistry.getRegistry("10.40.132.88", 1099);

            // 2. Procurar (lookup) pelo objeto remoto usando o nome lógico
            // É necessário fazer um cast para a interface remota.
            ControleRemoto stub = (ControleRemoto) registry.lookup("ServicoControleRemoto");

            System.out.println("Cliente conectado ao servidor com sucesso!");
            System.out.println("--- Simulação de Controle Remoto ---");

            // Menu interativo para o usuário
            Scanner scanner = new Scanner(System.in);
            int escolha = -1;

            while (escolha != 0) {
                System.out.println("\n--- MENU DE OPÇÕES ---");
                System.out.println("1. Ligar/Desligar TV");
                System.out.println("2. Aumentar Volume");
                System.out.println("3. Diminuir Volume");
                System.out.println("4. Trocar de Canal");
                System.out.println("5. Consultar Status da TV");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");

                try {
                    escolha = Integer.parseInt(scanner.nextLine());

                    switch (escolha) {
                        case 1:
                            stub.ligarDesligar();
                            System.out.println("Comando [Ligar/Desligar] enviado.");
                            break;
                        case 2:
                            stub.aumentarVolume();
                            System.out.println("Comando [Aumentar Volume] enviado.");
                            break;
                        case 3:
                            stub.diminuirVolume();
                            System.out.println("Comando [Diminuir Volume] enviado.");
                            break;
                        case 4:
                            System.out.print("Digite o número do novo canal: ");
                            int novoCanal = Integer.parseInt(scanner.nextLine());
                            stub.trocarCanal(novoCanal);
                            System.out.println("Comando [Trocar Canal] enviado.");
                            break;
                        case 5:
                            String status = stub.consultarStatus();
                            System.out.println("----------------------------");
                            System.out.println("STATUS ATUAL: " + status);
                            System.out.println("----------------------------");
                            break;
                        case 0:
                            System.out.println("Saindo do controle remoto...");
                            break;
                        default:
                            System.out.println("Opção inválida! Tente novamente.");
                            break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Por favor, digite um número.");
                }
            }
            scanner.close();

        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.toString());
            e.printStackTrace();
        }
    }
}