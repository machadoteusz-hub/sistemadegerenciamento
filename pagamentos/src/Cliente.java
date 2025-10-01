public class Cliente {
    private String nome;
    private String email;
    private String telefone;
    private String formaDePagamentoPreferida;

    public Cliente(String nome, String email, String formaDePagamentoPreferida, String telefone) {
        this.nome = nome;
        this.email = email;
        this.formaDePagamentoPreferida = formaDePagamentoPreferida;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getFormaDePagamentoPreferida() {
        return formaDePagamentoPreferida;
    }

    public void setFormaDePagamentoPreferida(String formaDePagamentoPreferida) {
        this.formaDePagamentoPreferida = formaDePagamentoPreferida;
    }
    public void atualizarDados(){
        System.out.println("Dados do cliente atualizados com sucesso.");
    }
}
