package media;

public class Album extends MediaItem{
    private String artist;
    private int year;
    private int trackCount;
    private final MediaType mediaType;


    public Album(int id, String artist, String title, int year, int trackCount) {
        super(id, title);
        this.artist = artist;
        this.year = year;
        this.trackCount = trackCount;
        mediaType = MediaType.ALBUM;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        if (artist != null)
            this.artist = artist;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0)
            this.year = year;
    }

    public int getTrackCount() {
        return trackCount;
    }

    public void setTrackCount(int trackCount) {
        if (trackCount > 0)
            this.trackCount = trackCount;
    }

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
