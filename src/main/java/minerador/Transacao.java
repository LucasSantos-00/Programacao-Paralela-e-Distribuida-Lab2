package minerador;

public class Transacao {
    private int idTransacao;
    private int desafio;
    private String solucao;
    private int vencedor;
    
    public Transacao(int idTransacao, int desafio) {
        this.idTransacao = idTransacao;
        this.desafio = desafio;
        this.solucao = null;
        this.vencedor = -1;
    }
    
    public int getIdTransacao() {
        return idTransacao;
    }
    
    public int getDesafio() {
        return desafio;
    }
    
    public String getSolucao() {
        return solucao;
    }
    
    public void setSolucao(String solucao) {
        this.solucao = solucao;
    }
    
    public int getVencedor() {
        return vencedor;
    }
    
    public void setVencedor(int vencedor) {
        this.vencedor = vencedor;
    }
    
    public boolean estaResolvida() {
        return vencedor != -1;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d, Desafio: %d, Solucao: %s, Vencedor: %d",
                idTransacao, desafio, solucao != null ? solucao : "N/A", vencedor);
    }
}

