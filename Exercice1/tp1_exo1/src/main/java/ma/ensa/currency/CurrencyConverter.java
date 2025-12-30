package ma.ensa.currency;


public class CurrencyConverter {
    private ExchangeRate exchangeRate;

    public CurrencyConverter(ExchangeRate exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public double convertMadToEur(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        }
        return amount * exchangeRate.getMadToEurRate();
    }

    public double convertEurToMad(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        }
        return amount * exchangeRate.getEurToMadRate();
    }
}