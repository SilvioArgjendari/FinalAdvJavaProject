package util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GenreList {

    private static final List<String> GENRES = Collections.unmodifiableList(Arrays.asList(
        "Literary Fiction",
        "Mystery",
        "Thriller",
        "Horror",
        "Historical",
        "Romance",
        "Western",
        "Bildungsroman",
        "Speculative Fiction",
        "Science Fiction",
        "Fantasy",
        "Dystopian",
        "Magical Realism",
        "Realist Literature"
    ));

    public static List<String> getGenres() {
        return GENRES;
    }
}
