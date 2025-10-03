package media;

//Serializable interface allows the object to be converted into a byte stream, enabling easy storage and transmission.
import java.io.Serializable;

/**
 * Abstract class representing a generic media item.
 */
public abstract class MediaItem implements Serializable {

    /**
     * The unique identifier for the media item.
     */
    private int id;

    /**
     * The title of the media item.
     */
    private String title;

    /**
     * Constructs a new MediaItem with the specified id and title.
     *
     * @param id    The unique identifier for the media item.
     * @param title The title of the media item.
     */
    public MediaItem(int id, String title){
        this.id = id;
        this.title = title;
    }

    /**
     * Gets the unique identifier of the media item.
     *
     * @return The id of the media item.
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the media item.
     * Ensures the id is non-negative.
     *
     * @param id The id to set.
     */
    public void setId(int id) {
        if (id >= 0)
            this.id = id;
    }

    /**
     * Gets the title of the media item.
     *
     * @return The title of the media item.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the media item.
     * Ensures the title is not null.
     *
     * @param title The title to set.
     */
    public void setTitle(String title) {
        if (title != null)
            this.title = title;
    }

    /**
     * Abstract method to provide a summary of the media item.
     * Must be implemented by subclasses.
     *
     * @return A string summary of the media item.
     */
    public abstract String summary();
}
