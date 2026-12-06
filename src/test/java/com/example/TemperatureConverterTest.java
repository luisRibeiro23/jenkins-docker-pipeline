package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperatureConverterTest {

    @Test
    void shouldConvertFahrenheitToCelsius() {
        double result =
            TemperatureConverter.fahrenheitToCelsius(32);

        assertEquals(0.0, result, 0.01);
    }

    @Test
    void shouldConvertCelsiusToFahrenheit() {
        double result =
            TemperatureConverter.celsiusToFahrenheit(100);

        assertEquals(212.0, result, 0.01);
    }
}

