

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class API4 {

	public static void main(String[] args) {
	        // JSON string to be deserialized
	        String jsonString = "{\n" +
	                            "  \"staus\": \"Success\",\n" +
	                            "  \"id\": 1,\n" +
	                            "  \"data\": [\n" +
	                            "    {\n" +
	                            "      \"movie\": \"kung fu panda\",\n" +
	                            "      \"percentageViewed\": 50.5\n" +
	                            "    },\n" +
	                            "    {\n" +
	                            "      \"movie\": \"kung fu panda 2\",\n" +
	                            "      \"percentageViewed\": 1.5\n" +
	                            "    }\n" +
	                            "  ]\n" +
	                            "}";

	        // Create ObjectMapper instance
	        ObjectMapper objectMapper = new ObjectMapper();

	        try {
	            // Deserialize JSON string into MovieResponse object
	            api2 movieResponse = objectMapper.readValue(jsonString, api2.class);

	            // Access data to verify deserialization
	            System.out.println("Status: " + movieResponse.getStaus());
	            System.out.println("ID: " + movieResponse.getId());
	            for (api2.MovieData movie : movieResponse.getData()) {
	                System.out.println("Movie: " + movie.getMovie());
	                System.out.println("Percentage Viewed: " + movie.getPercentageViewed());
	            }
	        } catch (JsonProcessingException e) {
	            e.printStackTrace();
	        }
	    
	

	}

}
