package Questao1;

public class InvoiceNotifier extends Notifier {

    @Override
    public void enviarEmail(Invoice inv){
        System.out.println("Enviando email: " + inv);
    }
}
