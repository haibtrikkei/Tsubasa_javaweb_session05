package ra.edu.service.impl;

import ra.edu.model.entity.Movie;
import ra.edu.repo.MovieRepo;
import ra.edu.service.MovieService;

import java.util.List;

public class MovieServiceImpl implements MovieService {
    @Override
    public List<Movie> getMovies() {
        return new MovieRepo().getMovies();
    }
}
