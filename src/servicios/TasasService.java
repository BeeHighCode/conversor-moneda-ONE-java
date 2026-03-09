package servicios;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TasasService {
    private final String API_KEY = "4f3ceddf1fe450602ff3d5f1"; // Reemplaza con tu key
    private final HttpClient client = HttpClient.newHttpClient();

    public double convertir(String desde, String hacia, double cantidad) {
        try {
            String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + desde + "/" + hacia;
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            double tasa = json.get("conversion_rate").getAsDouble();
            return cantidad * tasa;

        } catch (Exception e) {
            System.out.println("⚠️ Error conectando API: " + e.getMessage());
            return 0;
        }
    }
}
