import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


//Classe principal do Servidor RMI.
public class Servidor {

    public static void main(String[] args) {
        try {
            // 1. Instanciar o objeto de implementação
            ControleRemotoImpl obj = new ControleRemotoImpl();

            // 2. Obter a referência para o RMI Registry que já está em execução
            Registry registry = LocateRegistry.getRegistry(1099);

            // 3. Registrar (bind) o objeto remoto no registry com um nome lógico
            registry.bind("ServicoControleRemoto", obj);

            System.out.println("==========================================");
            System.out.println("      Servidor RMI está pronto!         ");
            System.out.println("Aguardando conexões dos clientes...");
            System.out.println("==========================================");

        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.toString());
            e.printStackTrace();
        }
    }
}