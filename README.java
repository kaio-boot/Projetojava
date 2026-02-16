import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Main {
    // Método para fazer requisição HTTP GET
    public static String getHTTP(String urlStr) throws Exception {
        URL url = new URL(urlStr);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }
        in.close();
        con.disconnect();
        return content.toString();
    }

    // Método simples para extrair valor de JSON por chave
    public static String getValue(String json, String key) {
        int index = json.indexOf("\"" + key + "\":");
        if (index == -1) return "Não encontrado";
        int start = json.indexOf(":", index) + 1;
        int end;
        if (json.charAt(start) == '"') {
            start += 1;
            end = json.indexOf("\"", start);
        } else {
            end = json.indexOf(",", start);
            if (end == -1) end = json.indexOf("}", start);
        }
        return json.substring(start, end).trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o nome ou número do Pokémon: ");
        String pokemon = sc.nextLine().toLowerCase();

        try {
            String json = getHTTP("https://pokeapi.co/api/v2/pokemon/" + URLEncoder.encode(pokemon, "UTF-8"));

            String name = getValue(json, "name");
            String height = getValue(json, "height");
            String weight = getValue(json, "weight");

            System.out.println("===== POKÉMON =====");
            System.out.println("Nome: " + name);
            System.out.println("Altura: " + height);
            System.out.println("Peso: " + weight);

            // Exemplo de habilidades
            System.out.println("Habilidades:");
            String[] parts = json.split("\"ability\":\\{");
            for (int i = 1; i < parts.length; i++) {
                String abilityName = getValue(parts[i], "name");
                System.out.println("- " + abilityName);
            }

        } catch (Exception e) {
            System.out.println("Erro ao buscar Pokémon: " + e.getMessage());
        }
    }
}
