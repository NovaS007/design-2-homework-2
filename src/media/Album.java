package media;

/**
 * Class representing an album media item.
 */
public class Album extends MediaItem{

    /**
     * The artist of the album.
     */
    private String artist;

    /**
     * The release year of the album.
     */
    private int year;

    /**
     * The number of tracks in the album.
     */
    private int trackCount;

    /**
     * The type of media, set to ALBUM.
     */
    private final MediaType mediaType;

    /**
     * Constructs a new Album object with the specified details.
     *
     * @param id         The unique identifier for the album.
     * @param artist     The artist of the album.
     * @param title      The title of the album.
     * @param year       The release year of the album.
     * @param trackCount The number of tracks in the album.
     */
    public Album(int id, String artist, String title, int year, int trackCount) {
        super(id, title);
        this.artist = artist;
        this.year = year;
        this.trackCount = trackCount;
        mediaType = MediaType.ALBUM;
    }

    /**
     * Gets the artist of the album.
     *
     * @return The artist of the album.
     */
    public String getArtist() {
        return artist;
    }

    /**
     * Sets the artist of the album.
     *
     * @param artist The artist to set. Ensures the artist is not null.
     */
    public void setArtist(String artist) {
        if (artist != null)
            this.artist = artist;
    }

    /**
     * Gets the release year of the album.
     *
     * @return The release year of the album.
     */
    public int getYear() {
        return year;
    }

    /**
     * Sets the release year of the album.
     *
     * @param year The release year to set. Ensures the year is positive.
     */
    public void setYear(int year) {
        if (year > 0)
            this.year = year;
    }

    /**
     * Gets the number of tracks in the album.
     *
     * @return The number of tracks in the album.
     */
    public int getTrackCount() {
        return trackCount;
    }

    /**
     * Sets the number of tracks in the album.
     *
     * @param trackCount The number of tracks to set. Ensures the track count is positive.
     */
    public void setTrackCount(int trackCount) {
        if (trackCount > 0)
            this.trackCount = trackCount;
    }


    /**
     * Provides a summary of the album details.
     *
     * @return A string summarizing the album's details.
     */
    @Override
    public String summary() {
        return "This is a: " + mediaType + ", " +
                "ID Number: " + getId() + ", " +
                "The artist is: " + artist + ", " +
                "The title of this album is: " + getTitle() + ", " +
                "This album was released in: " + year + ", " +
                "This album has " + trackCount + " tracks.";
    }
}
