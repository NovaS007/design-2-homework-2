package media;

/**
 * Class representing a movie media item.
 */
public class Movie extends MediaItem{

    /**
     * The director of the movie.
     */
    private String director;

    /**
     * The release year of the movie.
     */
    private int year;

    /**
     * The runtime of the movie in minutes.
     */
    private int runtimeMinutes;

    /**
     * The type of media, set to MOVIE.
     */
    private final MediaType mediaType;

    /**
     * Constructs a new Movie object with the specified details.
     *
     * @param id             The unique identifier for the movie.
     * @param title          The title of the movie.
     * @param director       The director of the movie.
     * @param year           The release year of the movie.
     * @param runtimeMinutes The runtime of the movie in minutes.
     */
    public Movie(int id, String title, String director, int year, int runtimeMinutes) {
        super(id, title);
        this.director = director;
        this.year = year;
        this.runtimeMinutes = runtimeMinutes;
        this.mediaType = MediaType.MOVIE;
    }

    /**
     * Gets the director of the movie.
     *
     * @return The director of the movie.
     */
    public String getDirector() {
        return director;
    }

    /** Sets the director of the movie.
     *
     * @param director The director to set. Ensures the director is not null.
     */
    public void setDirector(String director) {
        if (director != null)
            this.director = director;
    }

    /**
     * Gets the release year of the movie.
     *
     * @return The release year of the movie.
     */
    public int getYear() {
        return year;
    }

    /**
     * Sets the release year of the movie.
     *
     * @param year The release year to set. Ensures the year is positive.
     */
    public void setYear(int year) {
        if (year > 0)
            this.year = year;
    }

    /**
     * Gets the runtime of the movie in minutes.
     *
     * @return The runtime of the movie in minutes.
     */
    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    /**
     * Sets the runtime of the movie in minutes.
     *
     * @param runtimeMinutes The runtime to set. Ensures the runtime is positive.
     */
    public void setRuntimeMinutes(int runtimeMinutes) {
        if (runtimeMinutes > 0)
            this.runtimeMinutes = runtimeMinutes;
    }

    /**
     * Provides a summary of the movie details.
     *
     * @return A string summarizing the movie's details.
     */
    @Override
    public String summary() {
        return "This is a: " + mediaType + ", " +
                "ID Number: " + getId() + ", " +
                "The director is: " + director + ", " +
                "The title of this movie is: " + getTitle() + ", " +
                "This film was released in: " + year + ", " +
                "This film is " + runtimeMinutes + " minutes long.";
    }
}
