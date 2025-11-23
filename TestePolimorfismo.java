public class TestePolimorfismo {
    public static void main(String[] args) {

        MetodoPagamento cartao = new CartaoCredito("1234 5678 9999 0000");
        MetodoPagamento boleto = new Boleto("34191.00000.00000.000000.000000.00000");
        MetodoPagamento pix = new Pix("meuemail@exemplo.com");

        ProcessadorPagamento.processar(cartao, 150.75);
        ProcessadorPagamento.processar(boleto, 499.00);
        ProcessadorPagamento.processar(pix, 25.50);
    }
}

