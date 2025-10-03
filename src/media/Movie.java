package media;

public class Movie extends MediaItem{
    private String director;
    private int year;
    private int runtimeMinutes;
    private final MediaType mediaType;

    public Movie(int id, String title, String director, int year, int runtimeMinutes) {
        super(id, title);
        this.director = director;
        this.year = year;
        this.runtimeMinutes = runtimeMinutes;
        this.mediaType = MediaType.MOVIE;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0)
            this.year = year;
    }

    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }

    public void setRuntimeMinutes(int runtimeMinutes) {
        if (runtimeMinutes > 0)
            this.runtimeMinutes = runtimeMinutes;
    }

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
