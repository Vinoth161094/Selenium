		import java.util.List;


		public class api2 {

		    private String staus;  // Typo fixed to 'status'
		    private int id;
		    private List<MovieData> data;

		    // Getters and Setters
		    public String getStaus() {
		        return staus;
		    }

		    public void setStaus(String staus) {
		        this.staus = staus;
		    }

		    public int getId() {
		        return id;
		    }

		    public void setId(int id) {
		        this.id = id;
		    }

		    public List<MovieData> getData() {
		        return data;
		    }

		    public void setData(List<MovieData> data) {
		        this.data = data;
		    }

		    // MovieData class
		    public static class MovieData {
		        private String movie;
		        private double percentageViewed;  // Adjusted field name

		        // Getters and Setters
		        public String getMovie() {
		            return movie;
		        }

		        public void setMovie(String movie) {
		            this.movie = movie;
		        }

		        public double getPercentageViewed() {
		            return percentageViewed;
		        }

		        public void setPercentageViewed(double percentageViewed) {
		            this.percentageViewed = percentageViewed;
		        }
		    }
		}

