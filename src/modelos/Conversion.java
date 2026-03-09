package modelos;

public record Conversion(
        Moneda origen, Moneda destino,
        double cantidad, double resultado,
        String fecha
) {}
