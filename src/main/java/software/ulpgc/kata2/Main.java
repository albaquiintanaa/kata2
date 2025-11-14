package software.ulpgc.kata2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new RemoteMovieLoader().loadAll();
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}
