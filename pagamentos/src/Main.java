import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bem-vindo ao sistema de pagamentos!");
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite seu email: ");
        String email = scanner.nextLine();
        System.out.print("Digite seu telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Digite sua forma de pagamento preferida (Cartão de Crédito, Boleto, Pix): ");
        String formaDePagamentoPreferida = scanner.nextLine();
        Cliente cliente = new Cliente(nome, email, formaDePagamentoPreferida, telefone);
        System.out.println("Cliente cadastrado com sucesso!");
        System.out.print("Digite o ID do pagamento: ");
        String idPagamento = scanner.nextLine();
        System.out.print("Digite o valor do pagamento: ");
        double valorPagamento = scanner.nextDouble();
        scanner.nextLine(); // Consumir a nova linha
        System.out.print("Digite a data do pagamento (dd/mm/yyyy): ");
        String dataPagamento = scanner.nextLine();
        Pagamento pagamento = new Pagamento(idPagamento, valorPagamento, "Pendente", dataPagamento);
        System.out.println("Pagamento criado com sucesso!");
        FormaDePagamento formaDePagamento = new FormaDePagamento(formaDePagamentoPreferida, "Detalhes do pagamento");
        formaDePagamento.autorizarPagamento(valorPagamento);
        pagamento.processarPagamento();
        pagamento.confrimarPagamento();

    }
}