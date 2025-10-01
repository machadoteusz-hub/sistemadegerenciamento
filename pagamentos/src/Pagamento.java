public class Pagamento {
    private String id;
    private double valor;
    private String status;
    private String dataPagamento;

    public Pagamento(String id, double valor, String status, String dataPagamento) {
        this.id = id;
        this.valor = valor;
        this.status = status;
        this.dataPagamento = dataPagamento;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(String dataPagamento) {
        this.dataPagamento = dataPagamento;
    }
    public void processarPagamento(){
        System.out.println("Pagamento processado com sucesso.");
    }
    public void cancelarPagamento() {
        System.out.println("Pagamento cancelado com sucesso.");
    }
    public void confrimarPagamento(){
        if (pagamentoConcluido()){
            System.out.println("Pagamento confirmado com sucesso.");
        }else{
            System.out.println("Não foi possível confirmar o pagamento.");
        }
    }
    private boolean pagamentoConcluido(){
        return true;
    }

}
