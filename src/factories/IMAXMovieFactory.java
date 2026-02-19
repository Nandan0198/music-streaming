package factories;

import models.IMAXMovie;
import models.Movie;

public class IMAXMovieFactory implements MovieFactory {

    @Override
    public Movie createMovie(String title, int duration) {
        IMAXMovie movie = new IMAXMovie();
        movie.setTitle(title);
        movie.setDuration(duration);
        return movie;
    }
}
