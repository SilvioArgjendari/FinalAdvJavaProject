package beans;

import java.io.Serializable;
import java.util.List;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Named;
import util.GenreList;

@Named("genreBean")
@ApplicationScoped
public class GenreBean implements Serializable {

    private static final long serialVersionUID = 1L;

    public List<String> getGenres() {
        return GenreList.getGenres();
    }
}
