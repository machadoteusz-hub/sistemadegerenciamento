public class FormaDePagamento {
    private String tipoPagamento;
    private String detalhesPagamento;
    private boolean erroNoPagamento;

    public FormaDePagamento(String tipoPagamento, String detalhesPagamento) {
        this.tipoPagamento = tipoPagamento;
        this.detalhesPagamento = detalhesPagamento;
    }

    public String getTipoPagamento() {
        return tipoPagamento;
    }

    public void setTipoPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }

    public String getDetalhesPagamento() {
        return detalhesPagamento;
    }

    public void setDetalhesPagamento(String detalhesPagamento) {
        this.detalhesPagamento = detalhesPagamento;
    }

    public void autorizarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor + " autorizado com sucesso.");
    }

    public void estornarPagamento(double valor) {
        if (erroNoPagamento()) {
            System.out.println("Pagamento de R$" + valor + " estornado com sucesso.");
        } else {
            System.out.println("Não foi possível estornar o pagamento de R$" + valor + ".");
        }
    }

    private boolean erroNoPagamento() {
        return true;
    }
}
