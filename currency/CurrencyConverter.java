import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class CurrencyConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Currency Converter =====");

        System.out.print("Enter Base Currency (e.g., USD, INR, EUR): ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter Target Currency (e.g., USD, INR, EUR): ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        try {
            String apiUrl = "https://open.er-api.com/v6/latest/" + base;

            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                response.append(line);
            }

            br.close();

            JSONObject obj = new JSONObject(response.toString());

            if (obj.getString("result").equals("success")) {
                JSONObject rates = obj.getJSONObject("rates");

                if (rates.has(target)) {
                    double rate = rates.getDouble(target);
                    double converted = amount * rate;

                    System.out.printf("\n%.2f %s = %.2f %s%n",
                            amount, base, converted, target);
                } else {
                    System.out.println("Target currency not found.");
                }
            } else {
                System.out.println("Invalid base currency.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}