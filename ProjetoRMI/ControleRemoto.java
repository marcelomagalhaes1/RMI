import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface remota que define as operações de um controle remoto.
 * Todo método em uma interface remota deve declarar que pode lançar uma RemoteException.
 * Esta interface deve ser estendida pela interface java.rmi.Remote para indicar
 * que pode ser usada remotamente.
 */
public interface ControleRemoto extends Remote {

    /**
     * Alterna o estado de energia do aparelho (TV).
     * @throws RemoteException Se ocorrer um erro de comunicação RMI.
     */
    void ligarDesligar() throws RemoteException;

    /**
     * Aumenta o volume do aparelho em uma unidade.
     * @throws RemoteException Se ocorrer um erro de comunicação RMI.
     */
    void aumentarVolume() throws RemoteException;

    /**
     * Diminui o volume do aparelho em uma unidade.
     * @throws RemoteException Se ocorrer um erro de comunicação RMI.
     */
    void diminuirVolume() throws RemoteException;

    /**
     * Altera o canal do aparelho para um número específico.
     * @param novoCanal O número do novo canal.
     * @throws RemoteException Se ocorrer um erro de comunicação RMI.
     */
    void trocarCanal(int novoCanal) throws RemoteException;

    /**
     * Consulta e retorna o estado atual do aparelho (ligado/desligado, canal, volume).
     * @return Uma String formatada com o status atual da TV.
     * @throws RemoteException Se ocorrer um erro de comunicação RMI.
     */
    String consultarStatus() throws RemoteException;
}