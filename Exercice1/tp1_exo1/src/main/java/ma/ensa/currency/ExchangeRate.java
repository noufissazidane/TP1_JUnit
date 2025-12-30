package ma.ensa.currency;

public class ExchangeRate {
    private double madToEurRate;
    private double eurToMadRate;

    public ExchangeRate(double madToEurRate, double eurToMadRate) {
        validateRates(madToEurRate, eurToMadRate);
        this.madToEurRate = madToEurRate;
        this.eurToMadRate = eurToMadRate;
    }

    public double getMadToEurRate() {
        return madToEurRate;
    }

    public void setMadToEurRate(double madToEurRate) {
        if (madToEurRate <= 0) {
            throw new IllegalArgumentException("Le taux doit être positif !");
        }
        this.madToEurRate = madToEurRate;
    }

    public double getEurToMadRate() {
        return eurToMadRate;
    }

    public void setEurToMadRate(double eurToMadRate) {
        if (eurToMadRate <= 0) {
            throw new IllegalArgumentException("Le taux doit être positif !");
        }
        this.eurToMadRate = eurToMadRate;
    }

    private void validateRates(double rate1, double rate2) {
        if (rate1 <= 0 || rate2 <= 0) {
            throw new IllegalArgumentException("Les taux doivent être positifs !");
        }
    }
}