package servicios;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import modelos.Conversion;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class HistorialService {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final String ARCHIVO = "historial.json";

    public void guardar(List<Conversion> historial) {
        try (FileWriter writer = new FileWriter(ARCHIVO)) {
            gson.toJson(historial, writer);
            System.out.println("📁 Historial guardado en historial.json");
        } catch (IOException e) {
            System.out.println("⚠️ Error guardando historial: " + e.getMessage());
        }
    }
}
