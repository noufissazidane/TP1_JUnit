package ma.ensa.currency;

import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class CurrencyConverterTest {


    @Test
    void testConversionStandard() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);
        assertEquals(9.0, converter.convertMadToEur(100), 0.001);
    }

    @Test
    void testConversionInverse() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);
        assertEquals(111.1, converter.convertEurToMad(10), 0.001);
    }

    @Test
    void testMontantZero() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);
        assertEquals(0.0, converter.convertMadToEur(0));
    }

    @Test
    void testMontantNegatif() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);
        assertThrows(IllegalArgumentException.class, () -> converter.convertMadToEur(-50));
    }

    @Test
    void testValeursAleatoires() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);
        Random random = new Random();

        for (int i = 0; i < 5; i++) {
            double randomAmount = 100 * random.nextDouble(); // Nombre entre 0 et 100
            double expected = randomAmount * 0.09;
            assertEquals(expected, converter.convertMadToEur(randomAmount), 0.0001, "Test aléatoire échoué");
        }
    }


    @Test
    void testExchangeRateSetters() {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);

        rate.setMadToEurRate(0.10);
        assertEquals(0.10, rate.getMadToEurRate(), "Le setter aurait dû mettre à jour le taux");

        assertThrows(IllegalArgumentException.class, () -> rate.setMadToEurRate(-0.5));
        assertThrows(IllegalArgumentException.class, () -> rate.setMadToEurRate(0));
    }


    @Test
    void testConstructorValidation() {

        // Cas 1 : Taux négatif
        assertThrows(IllegalArgumentException.class, () -> {
            new ExchangeRate(-1.0, 10.0);
        });

        // Cas 2 : Taux nul
        assertThrows(IllegalArgumentException.class, () -> {
            new ExchangeRate(10.0, 0.0);
        });
    }

    @Test
    void testGetters() {
        ExchangeRate rate = new ExchangeRate(2.0, 3.0);
        assertEquals(2.0, rate.getMadToEurRate());
        assertEquals(3.0, rate.getEurToMadRate());
    }
}