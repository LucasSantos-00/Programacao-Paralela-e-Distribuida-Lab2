package minerador;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServicoMinerador extends Remote {
    int obterIdTransacao() throws RemoteException;
    int obterDesafio(int idTransacao) throws RemoteException;
    int obterStatusTransacao(int idTransacao) throws RemoteException;
    int submeterDesafio(int idTransacao, int idCliente, String solucao) throws RemoteException;
    int obterVencedor(int idTransacao) throws RemoteException;
    String obterSolucao(int idTransacao) throws RemoteException;
}

