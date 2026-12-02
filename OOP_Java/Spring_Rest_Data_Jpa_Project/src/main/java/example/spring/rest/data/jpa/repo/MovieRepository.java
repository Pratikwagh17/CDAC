package example.spring.rest.data.jpa.repo;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import example.spring.rest.data.jpa.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Integer>{
	Collection<Movie> findByGenre(String genre); // this method is used for fetched movies by using genre
	
	@Query("select m from Movie m where m.duration < :dur")
	Collection<Movie> findByDuration(@Param("dur") int duration);
}
