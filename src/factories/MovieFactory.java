package factories;

import models.Movie;

public interface MovieFactory {
    Movie createMovie(String title, int duration);
}
