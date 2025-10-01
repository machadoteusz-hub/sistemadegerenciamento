public class Pedido {
    private int id;
    private String listaDeProdutos;
    private double valorTotal;
    private String statusDoPedido;
    private String dataDoPedido;

    public Pedido(int id, String listaDeProdutos, double valorTotal, String statusDoPedido, String dataDoPedido) {
        this.id = id;
        this.listaDeProdutos = listaDeProdutos;
        this.valorTotal = valorTotal;
        this.statusDoPedido = statusDoPedido;
        this.dataDoPedido = dataDoPedido;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getListaDeProdutos() {
        return listaDeProdutos;
    }

    public void setListaDeProdutos(String listaDeProdutos) {
        this.listaDeProdutos = listaDeProdutos;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getStatusDoPedido() {
        return statusDoPedido;
    }

    public void setStatusDoPedido(String statusDoPedido) {
        this.statusDoPedido = statusDoPedido;
    }

    public String getDataDoPedido() {
        return dataDoPedido;
    }

    public void setDataDoPedido(String dataDoPedido) {
        this.dataDoPedido = dataDoPedido;
    }
    public void calcularValorTotal(){
        System.out.println("Valor total do pedido calculado com sucesso.");
    }
    public void finalizarPedido(){
        System.out.println("Pedido finalizado com sucesso.");
    }

}
