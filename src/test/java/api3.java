
	import com.fasterxml.jackson.core.JsonProcessingException;
	import com.fasterxml.jackson.databind.ObjectMapper;

	import java.util.Arrays;

public class api3 {
	
public static void main(String[] args) {
	        // Create MovieData objects
	        api2.MovieData movie1 = new api2.MovieData();
	        movie1.setMovie("kung fu panda");
	        movie1.setPercentageViewed(50.5);

	        api2.MovieData movie2 = new api2.MovieData();
	        movie2.setMovie("kung fu panda 2");
	        movie2.setPercentageViewed(1.5);

	        // Create MovieResponse object and set its fields
	        api2 movieResponse = new api2();
	        movieResponse.setStaus("Success");
	        movieResponse.setId(1);
	        movieResponse.setData(Arrays.asList(movie1, movie2));

	        // Serialize to JSON
	        ObjectMapper objectMapper = new ObjectMapper();
	        try {
	            String jsonString = objectMapper.writeValueAsString(movieResponse);
	            System.out.println(jsonString);
	        } catch (JsonProcessingException e) {
	            e.printStackTrace();
	        }
	    }
	
	// TODO Auto-generated method stub

}




