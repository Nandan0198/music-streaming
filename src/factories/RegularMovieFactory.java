package factories;

import models.Movie;
import models.RegularMovie;

public class RegularMovieFactory implements MovieFactory {

    @Override
    public Movie createMovie(String title, int duration) {
        RegularMovie movie = new RegularMovie();
        movie.setTitle(title);
        movie.setDuration(duration);
        return movie;
    }
}
