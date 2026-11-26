package util;

public class CurrencyConverter {
    public static final double TAX = 0.06;
    

    public static double ValueInReal(double dollarValue, double realValue) {
        return (dollarValue * realValue) + ((dollarValue * realValue))*TAX;

    }

}
