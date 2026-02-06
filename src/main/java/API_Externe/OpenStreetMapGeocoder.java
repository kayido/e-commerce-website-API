package API_Externe;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.json.JSONArray;
import org.json.JSONObject;

public class OpenStreetMapGeocoder {

    private static final String NOMINATIM_URL = "https://nominatim.openstreetmap.org/search";

    
    public OpenStreetMapGeocoder(){
        
    }
    public static void main(String[] args) {
        try {
            String address = "1600 Amphitheatre Parkway, Mountain View, CA";
            double[] coordinates = getCoordinates(address);
            
            if (coordinates != null) {
                System.out.println("Adresse: " + address);
                System.out.println("Latitude: " + coordinates[0]);
                System.out.println("Longitude: " + coordinates[1]);
            } else {
                System.out.println("Aucune coordonnée trouvée pour cette adresse.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static double[] getCoordinates(String address) throws Exception {
        // Encoder l'adresse pour l'URL
        String encodedAddress = URLEncoder.encode(address, StandardCharsets.UTF_8.toString());
        
        // Construire l'URL de requête
        String requestUrl = NOMINATIM_URL + "?q=" + encodedAddress + "&format=json&limit=1";
        
        // Configurer la connexion HTTP
        URL url = new URL(requestUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        
        // Ajouter un User-Agent (requis par Nominatim)
        connection.setRequestProperty("User-Agent", "JavaGeocoder/1.0");
        
        // Lire la réponse
        int responseCode = connection.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();
            
            // Parser la réponse JSON
            JSONArray jsonArray = new JSONArray(response.toString());
            if (jsonArray.length() > 0) {
                JSONObject firstResult = jsonArray.getJSONObject(0);
                double lat = firstResult.getDouble("lat");
                double lon = firstResult.getDouble("lon");
                return new double[]{lat, lon};
            }
        } else {
            System.err.println("Erreur de requête: " + responseCode);
        }
        
        return null;
    }
}