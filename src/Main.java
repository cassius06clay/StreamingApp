import java.io.IOException;
import java.net.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.print("enter your url");
        Scanner input=new Scanner(System.in);
        String temp=input.nextLine();

        try {
            URI url = new URI(temp);
            HttpRequest request= HttpRequest.newBuilder()
                    .uri(url)
                    .GET()
                    .build();
            HttpClient client=HttpClient.newHttpClient();

            HttpResponse<String> response =client.send(request,HttpResponse.BodyHandlers.ofString());
           // System.out.print(response.body());
            System.out.println(response.headers());
           // System.out.println(response.statusCode());
        }

        catch (URISyntaxException e) {
            System.out.print("Invalid Url");
        }
        catch(IOException e){
            System.out.print("something went wrong while communicating");
        }
        catch(InterruptedException e){
            System.out.print("Connection timed out");
        }
        //  String url=input.nextLine();

    }
}