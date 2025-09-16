package Questao7;

public class PaymentResult {

    boolean sucesso;
    String authCode;


    public PaymentResult(boolean sucesso, String authCode) {
        this.sucesso = sucesso;
        this.authCode = authCode;
    }
}
