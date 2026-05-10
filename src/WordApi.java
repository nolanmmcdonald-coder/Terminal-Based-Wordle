import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;

public class WordApi {
    public static ArrayList<String> getWords(){
        ArrayList<String> words = new ArrayList<>();
        
        try {
            //API URL
            String url = "https://api.datamuse.com/words?sp=?????&max=1000";

            //creates a default HTTP client to make- creates object that knows how to send requests 
            HttpClient client = HttpClient.newHttpClient();

            //creates request object, use builder to create the request with url then build
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            //stores API response in a string. 
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            //spilts api response because response is formated like this : {"word":"apple","score":123}
            String[] parts = response.body().split("\"word\":\"");

            for (int i = 1; i < parts.length; i++) {
                String word = parts[i].split("\"")[0];

                if (word.length() == 5 && word.matches("[a-zA-Z]+")) {
                    words.add(word.toLowerCase());
                }
            }

        } catch (Exception e) {
            System.out.println("Can't load words");
        }
        return words;
    }
    
}
