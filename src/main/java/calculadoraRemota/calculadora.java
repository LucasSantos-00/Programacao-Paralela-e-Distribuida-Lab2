package calculadoraRemota;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface calculadora extends Remote {
    double add(double a, double b) throws RemoteException;
    double sub(double a, double b) throws RemoteException;
    double mul(double a, double b) throws RemoteException;
    double div(double a, double b) throws RemoteException; // pode lançar RemoteException para divisão por zero tratada externamente
}
