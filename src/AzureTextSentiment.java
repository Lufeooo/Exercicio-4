
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class AzureTextSentiment {
    public static void main(String[] args) throws Exception {

        String endpoint = "https://atividadeti2.cognitiveservices.azure.com/";
        String key = System.getenv("AZURE_TEXT_ANALYTICS_KEY");
        String path = "/text/analytics/v3.0/sentiment";

        String url = endpoint + path;

String jsonBody = """
{
  "documents": [
    {"id": "1", "language": "pt", "text": "Eu adorei esse filme, foi maravilhoso!"},
    {"id": "2", "language": "pt", "text": "O atendimento foi péssimo e demorado."},
    {"id": "3", "language": "pt", "text": "O produto é ok, mas nada de especial."},
    {"id": "4", "language": "pt", "text": "Estou muito feliz com a qualidade do serviço."},
    {"id": "5", "language": "pt", "text": "O aplicativo trava toda hora, uma experiência horrível."},
    {"id": "6", "language": "pt", "text": "Achei o preço justo e o atendimento rápido."},
    {"id": "7", "language": "pt", "text": "Nada a reclamar, tudo funcionou perfeitamente."},
    {"id": "8", "language": "pt", "text": "Esperava mais do produto, me decepcionou um pouco."},
    {"id": "9", "language": "pt", "text": "A comida estava fria e sem gosto."},
    {"id": "10", "language": "pt", "text": "A interface é intuitiva e bonita, gostei bastante."}
  ]
}
""";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .header("Ocp-Apim-Subscription-Key", key)
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status HTTP: " + response.statusCode());
        System.out.println("Resposta da API:");
        System.out.println(response.body());
    }
}
