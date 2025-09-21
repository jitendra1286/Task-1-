import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter base currency (e.g. USD): ");
            String baseCurrency = sc.next().toUpperCase();

            System.out.print("Enter target currency (e.g. INR): ");
            String targetCurrency = sc.next().toUpperCase();

            System.out.print("Enter amount to convert: ");
            double amount = sc.nextDouble();

            String urlStr = "https://open.er-api.com/v6/latest/" + baseCurrency;
            URL url = new URL(urlStr);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            String json = response.toString();

            // simple search without JSON library
            String search = "\"" + targetCurrency + "\":";
            int index = json.indexOf(search);
            if (index == -1) {
                System.out.println("Invalid target currency code!");
                return;
            }

            int start = index + search.length();
            int end = json.indexOf(",", start);
            if (end == -1) end = json.indexOf("}", start);

            double rate = Double.parseDouble(json.substring(start, end).trim());

            double convertedAmount = amount * rate;

            System.out.println(amount + " " + baseCurrency + " = " + convertedAmount + " " + targetCurrency);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}
