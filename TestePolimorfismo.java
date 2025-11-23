public class TestePolimorfismo {
    public static void main(String[] args) {

        MetodoPagamento cartao = new CartaoCredito("1234-5678-9999-0000");
        MetodoPagamento boleto = new Boleto("978654321000111222333444");
        MetodoPagamento pix = new Pix("meuemail@teste.com");

        ProcessadorPagamento.processar(cartao, 150.75);
        ProcessadorPagamento.processar(boleto, 499.00);
        ProcessadorPagamento.processar(pix, 25.50);
    }
}
