package modelos;

public enum Moneda {
    USD("Dólar Americano", "$"),
    EUR("Euro", "€"),
    GBP("Libra Esterlina", "£"),
    JPY("Yen Japonés", "¥"),
    KRW("Won Coreano", "₩"),
    COP("Peso Colombiano", "$");

    private final String nombre;
    private final String simbolo;

    Moneda(String nombre, String simbolo) {
        this.nombre = nombre;
        this.simbolo = simbolo;
    }

    public String getNombre() { return nombre; }
    public String getSimbolo() { return simbolo; }
}
