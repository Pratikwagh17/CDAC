package example.spring.rest.data.jpa.service;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import example.spring.rest.data.jpa.entity.Movie;
import example.spring.rest.data.jpa.repo.MovieRepository;

@Service
public class MovieService {
	@Autowired
	private MovieRepository movieRepo;
	
	public Collection<Movie> getAllMovies(){
//	 	List<Movie> allMovies = movieRepo.findAll();
//		
//		return allMovies;
		return movieRepo.findAll();
		
	}
	public Movie getMovieById(Integer movieID) {
		/*Movie foundMovie=null;
		Optional<Movie> ofRef = movieRepo.findById(movieID);
		if(opRef.isPresent())
			foundMovie = opRef.get();
		return foundMovie;  */
		
		 return movieRepo.findById(movieID).orElse(null);
		
	}
	public void createMovie(Movie newMovie) {
		movieRepo.save(newMovie);
	}
	public void updateMovie(Movie updateMovie) {
		movieRepo.save(updateMovie);
	}
	public void deleteMovieById(Integer movieId) {
		movieRepo.deleteById(movieId);
	}
	public Collection<Movie> getMovieByGenre(String genre){
		return movieRepo.findByGenre(genre);
	}
	public Collection<Movie> getMovieByDuration(int duration){
		return movieRepo.findByDuration(duration);
	}
}
