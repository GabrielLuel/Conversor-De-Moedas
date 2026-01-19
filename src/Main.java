import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main
{
    static void main()
    {
        int option = 0;
        String url = "https://v6.exchangerate-api.com/v6/2c14879855699d40e15808a6/latest/USD";
        Scanner scanner = new Scanner(System.in);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try
        {
            System.out.println("*****************************************");
            System.out.println("Seja Bem Vindo ao Conversor de Moedas! \n");
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject object = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonObject rates = object.getAsJsonObject("conversion_rates");

            do
            {
                System.out.println(
                                "1) Dolar => Peso argentino \n" +
                                "2) Peso argentino => Dolar \n" +
                                "3) Dolar => Real brasileiro \n" +
                                "4) Real brasileiro => Dolar \n" +
                                "5) Dolar => Peso colombiano \n" +
                                "6) Peso colombiano => Dolar \n" +
                                "7) Sair");

                System.out.println("Escolha uma Opção válida: \n");
                System.out.println("*****************************************");
                System.out.println();

                option = scanner.nextInt();

                if(option == 1)
                {
                    System.out.println("Valor corresponde a: " + RequestConvertion("ARS", rates) + " [ARS]");
                    System.out.println();
                }else if(option == 2)
                {
                    System.out.println("Valor corresponde a: " + RequestDolar("ARS", rates) + " [ARS]");
                    System.out.println();
                } else if (option == 3)
                {
                    System.out.println("Valor corresponde a: " + RequestConvertion("BRL", rates) + " [BRL]");
                    System.out.println();
                } else if (option == 4)
                {
                    System.out.println("Valor corresponde a: " + RequestDolar("BRL", rates) + " [BRL]");
                    System.out.println();
                } else if (option == 5)
                {
                    System.out.println("Valor corresponde a: " + RequestConvertion("COP", rates) + " [COP]");
                    System.out.println();
                } else if (option == 6)
                {
                    System.out.println("Valor corresponde a: " + RequestDolar("COP", rates) + " [COP]");
                    System.out.println();
                }
            }while (option != 7);

        }catch (Exception ex)
        {
            throw new RuntimeException(ex);
        }
    }

    public static double RequestDolar(String type, JsonObject rate)
    {
        double ars = rate.get(type).getAsDouble();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor que deseja converter: ");
        var value = scanner.nextFloat();
        return value / ars;
    }

    public static double RequestConvertion(String type, JsonObject rate)
    {
        double ars = rate.get(type).getAsDouble();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o valor que deseja converter: ");
        var value = scanner.nextFloat();

        return (value * ars);
    }
}