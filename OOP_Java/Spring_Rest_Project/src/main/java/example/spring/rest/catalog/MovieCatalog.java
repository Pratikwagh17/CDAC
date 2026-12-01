package example.spring.rest.catalog;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import example.spring.rest.entity.Movie;

public class MovieCatalog {  // Maintains a catalog of movies
	private static Map<Integer,Movie> allMovies;
	static {
		allMovies = new HashMap<>();
		Movie m1 = new Movie(101,"Neerja","Inspiration",135);
		Movie m2 = new Movie(102,"Major","Motivational",355);
		Movie m3 = new Movie(103,"Jailer2","Thriller",213);
		Movie m4 = new Movie(104,"Marco","Voilence",335);
		
		allMovies.put(m1.getMovieId(),m1);
		allMovies.put(m2.getMovieId(),m2);
		allMovies.put(m3.getMovieId(),m3);
		allMovies.put(m4.getMovieId(),m4);
	}
	
	public static Collection<Movie> getAllMovies(){
		return allMovies.values();
		
	}
}
