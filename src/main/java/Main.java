import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) {

        try {

            String endpoint =
                    "endpoint";

            String key =
                    "chave";

            byte[] imageBytes =
                    Files.readAllBytes(
                        Paths.get(
                            Main.class
                                .getClassLoader()
                                .getResource("imagem.png")
                                .toURI()
                        )
                    );

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(
                            endpoint +
                            "/vision/v3.2/ocr?language=unk"))
                    .header(
                            "Ocp-Apim-Subscription-Key",
                            key)
                    .header(
                            "Content-Type",
                            "application/octet-stream")
                    .POST(HttpRequest.BodyPublishers
                            .ofByteArray(imageBytes))
                    .build();

            HttpClient client =
                    HttpClient.newHttpClient();

            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString());

            System.out.println(response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
