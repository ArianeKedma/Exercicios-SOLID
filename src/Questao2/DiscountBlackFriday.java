package Questao2;

public class DiscountBlackFriday extends DiscountPolicy{

    @Override
    public double apply(double amount){
        return amount *0.3;
    }
}