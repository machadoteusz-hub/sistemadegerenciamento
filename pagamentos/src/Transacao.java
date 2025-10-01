public class Transacao {
    private String idTransacao;
    private String statusTransacao;
    private String dataTransacao;
    private double valorTransacao;

    public Transacao(String idTransacao, String statusTransacao, String dataTransacao, double valorTransacao) {
        this.idTransacao = idTransacao;
        this.statusTransacao = statusTransacao;
        this.dataTransacao = dataTransacao;
        this.valorTransacao = valorTransacao;
    }

    public String getIdTransacao() {
        return idTransacao;
    }

    public void setIdTransacao(String idTransacao) {
        this.idTransacao = idTransacao;
    }

    public String getStatusTransacao() {
        return statusTransacao;
    }

    public void setStatusTransacao(String statusTransacao) {
        this.statusTransacao = statusTransacao;
    }

    public String getDataTransacao() {
        return dataTransacao;
    }

    public void setDataTransacao(String dataTransacao) {
        this.dataTransacao = dataTransacao;
    }

    public double getValorTransacao() {
        return valorTransacao;
    }

    public void setValorTransacao(double valorTransacao) {
        this.valorTransacao = valorTransacao;
    }
    public void registrarTransacao(){
        System.out.println("Transação registrada com sucesso.");
    }
    public void consultarStatus(){
        System.out.println("Status da transação consultado com sucesso.");
    }
}
