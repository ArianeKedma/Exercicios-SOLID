package Questao7;

public class FreeTrialService implements PaymentGateway{


    @Override
    public PaymentResult charge(double amount) {
        return new PaymentResult(true, null);
    }
}