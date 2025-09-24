import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implementação concreta da interface ControleRemoto.
 * Esta classe contém a lógica de negócio do servidor (a "TV").
 * Ela estende UnicastRemoteObject para se tornar um objeto remoto que pode ser
 * exportado e acessado via RMI.
 */
public class ControleRemotoImpl extends UnicastRemoteObject implements ControleRemoto {

    // Variáveis de estado da "TV"
    private boolean ligada;
    private int volume;
    private int canal;

    // Constantes para limites
    private static final int VOLUME_MAX = 100;
    private static final int VOLUME_MIN = 0;

    /**
     * Construtor da implementação.
     * O construtor de uma classe que estende UnicastRemoteObject deve lançar RemoteException.
     * @throws RemoteException
     */
    protected ControleRemotoImpl() throws RemoteException {
        super(); // Chama o construtor da superclasse UnicastRemoteObject
        // Estado inicial da TV
        this.ligada = false;
        this.volume = 10;
        this.canal = 1;
    }

    @Override
    public void ligarDesligar() throws RemoteException {
        this.ligada = !this.ligada;
        String estado = this.ligada ? "ligada" : "desligada";
        System.out.println(">> Comando recebido: Ligar/Desligar. TV foi " + estado + ".");
    }

    @Override
    public void aumentarVolume() throws RemoteException {
        if (ligada && this.volume < VOLUME_MAX) {
            this.volume++;
            System.out.println(">> Comando recebido: Aumentar Volume. Novo volume: " + this.volume);
        } else {
             System.out.println(">> Comando ignorado: A TV está desligada ou o volume já está no máximo.");
        }
    }

    @Override
    public void diminuirVolume() throws RemoteException {
        if (ligada && this.volume > VOLUME_MIN) {
            this.volume--;
            System.out.println(">> Comando recebido: Diminuir Volume. Novo volume: " + this.volume);
        } else {
            System.out.println(">> Comando ignorado: A TV está desligada ou o volume já está no mínimo.");
        }
    }

    @Override
    public void trocarCanal(int novoCanal) throws RemoteException {
        if (ligada && novoCanal > 0) {
            this.canal = novoCanal;
            System.out.println(">> Comando recebido: Trocar Canal. Novo canal: " + this.canal);
        } else {
            System.out.println(">> Comando ignorado: A TV está desligada ou o canal é inválido.");
        }
    }

    @Override
    public String consultarStatus() throws RemoteException {
        System.out.println(">> Comando recebido: Consultar Status.");
        if (!ligada) {
            return "TV Desligada";
        }
        return String.format("TV Ligada | Canal: %d | Volume: %d", this.canal, this.volume);
    }
}