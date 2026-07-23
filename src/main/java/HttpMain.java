import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Application;
import java.io.*;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
public class HttpMain {
    public static void main(String[] args) {
        System.out.print("enter your url");
        Scanner input=new Scanner(System.in);
        String temp=input.nextLine();
        ObjectMapper mapper = new ObjectMapper();
        try {
            URI url = new URI(temp);
            HttpRequest request= HttpRequest.newBuilder()
                    .uri(url)
                    .GET()
                    .build();
            HttpClient client=HttpClient.newHttpClient();

            HttpResponse<String> response =client.send(request,HttpResponse.BodyHandlers.ofString());
           String json=response.body();
           JsonParsingTest parse=mapper.readValue(json,JsonParsingTest.class);
            // System.out.print(response.body());
            //System.out.println(response.headers());
           // System.out.println(response.statusCode());
            System.out.print("title: "+parse.title);
        }

        catch (URISyntaxException e) {
            System.out.println(e);
        }
        catch(IOException e){
            System.out.println(e);
        }
        catch(InterruptedException e){
            System.out.println(e);

        }
        //  String url=input.nextLine();

    }
}