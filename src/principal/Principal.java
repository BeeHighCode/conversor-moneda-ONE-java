package principal;

import modelos.Conversion;
import modelos.Moneda;
import servicios.HistorialService;
import servicios.TasasService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private final TasasService servicio = new TasasService();
    private final HistorialService historialService = new HistorialService();
    private final List<Conversion> historial = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public void run() {
        System.out.println("🌍 Bienvenido al Conversor Global - Mateo desde Bogotá ❤️");
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();
            if (opcion == 7) {
                mostrarHistorial();
            } else if (opcion == 8) {
                historialService.guardar(historial);
                continuar = false;
                System.out.println("¡Hasta pronto! 🌟");
            } else {
                procesarConversion(opcion);
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n====== MENÚ ======");
        System.out.println("1. COP → USD");
        System.out.println("2. USD → COP");
        System.out.println("3. COP → EUR");
        System.out.println("4. EUR → COP");
        System.out.println("5. COP → JPY");
        System.out.println("6. JPY → COP");
        System.out.println("7. Ver historial");
        System.out.println("8. Salir");
        System.out.print("Elige opción: ");
    }

    private int leerOpcion() {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Opción inválida.");
            return -1;
        }
    }

    private void procesarConversion(int opcion) {
        String[][] pares = {
                {"COP","USD"}, {"USD","COP"},
                {"COP","EUR"}, {"EUR","COP"},
                {"COP","JPY"}, {"JPY","COP"}
        };
        if (opcion < 1 || opcion > 6) {
            System.out.println("⚠️ Opción inválida.");
            return;
        }
        String desde = pares[opcion-1][0];
        String hacia = pares[opcion-1][1];
        System.out.print("💰 Ingresa la cantidad en " + desde + ": ");
        try {
            double cantidad = Double.parseDouble(sc.nextLine());
            double resultado = servicio.convertir(desde, hacia, cantidad);
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            System.out.printf("✅ %.2f %s = %.2f %s%n", cantidad, desde, resultado, hacia);
            historial.add(new Conversion(Moneda.valueOf(desde), Moneda.valueOf(hacia), cantidad, resultado, fecha));
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Solo números válidos.");
        }
    }

    private void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("📭 Sin conversiones aún.");
            return;
        }
        System.out.println("\n📜 Historial:");
        historial.forEach(c -> System.out.printf("[%s] %.2f %s → %.2f %s%n",
                c.fecha(), c.cantidad(), c.origen(), c.resultado(), c.destino()));
    }

    public static void main(String[] args) {
        new Principal().run();
    }
}
