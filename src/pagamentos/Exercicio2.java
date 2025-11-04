package pagamentos;

interface MetodoPagamento {
    boolean processarPagamento(double valor);
}

class CartaoCredito implements MetodoPagamento {
    private String numeroCartao, nomeTitular, validade;

    public CartaoCredito(String numeroCartao, String nomeTitular, String validade) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.validade = validade;
    }

    @Override
    public boolean processarPagamento(double valor) {
        if (valor > 0) {
            System.out.println("Pagamento de R$" + valor + " com cartão de crédito processado.");
            return true;
        }
        System.out.println("Falha no pagamento com cartão de crédito.");
        return false;
    }
}

class Boleto implements MetodoPagamento {
    private String codigoBarra, dataVencimento;

    public Boleto(String codigoBarra, String dataVencimento) {
        this.codigoBarra = codigoBarra;
        this.dataVencimento = dataVencimento;
    }

    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento com boleto gerado (R$" + valor + "). Pague até " + dataVencimento + ".");
        return true;
    }
}

class Pix implements MetodoPagamento {
    private String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public boolean processarPagamento(double valor) {
        System.out.println("Pagamento de R$" + valor + " via Pix realizado para a chave " + chavePix + ".");
        return true;
    }
}

public class Exercicio2 {
    public static void realizarPagamento(MetodoPagamento metodo, double valor) {
        metodo.processarPagamento(valor);
    }

    public static void executar() {
        System.out.println("\n=== Exercício 2: Sistema de Pagamento ===");

        MetodoPagamento cartao = new CartaoCredito("1234-5678-9999-0000", "Pedro Victor", "12/28");
        MetodoPagamento boleto = new Boleto("123456789000987654", "10/11/2025");
        MetodoPagamento pix = new Pix("pedro@pix.com");

        realizarPagamento(cartao, 250.00);
        realizarPagamento(boleto, 400.00);
        realizarPagamento(pix, 125.50);
    }
}
