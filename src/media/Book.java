package media;

/**
 * Class representing a book media item.
 */
public class Book extends MediaItem {

    /**
     * The author of the book.
     */
    private String author;

    /**
     * The publication year of the book.
     */
    private int year;

    /**
     * The number of pages in the book.
     */
    private int pageCount;

    /**
     * The type of media, set to BOOK.
     */
    private final MediaType mediaType;

    /**
     * Constructs a new Book object with the specified details.
     *
     * @param id        The unique identifier for the book.
     * @param title     The title of the book.
     * @param author    The author of the book.
     * @param year      The publication year of the book.
     * @param pageCount The number of pages in the book.
     */
    public Book(int id, String title, String author, int year, int pageCount) {
        super(id, title);
        this.author = author;
        this.year = year;
        this.pageCount = pageCount;
        mediaType = MediaType.BOOK;
    }

    /**
     * Gets the author of the book.
     *
     * @return The author of the book.
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the book.
     *
     * @param author The author to set. Ensures the author is not null.
     */
    public void setAuthor(String author) {
        if (author != null)
            this.author = author;
    }

    /**
     * Gets the publication year of the book.
     *
     * @return The publication year of the book.
     */
    public int getYear() {
        return year;
    }

    /**
     * Sets the publication year of the book.
     *
     * @param year The publication year to set. Ensures the year is positive.
     */
    public void setYear(int year) {
        if (year > 0)
            this.year = year;
    }

    /**
     * Gets the number of pages in the book.
     *
     * @return The number of pages in the book.
     */
    public int getPageCount() {
        return pageCount;
    }

    /**
     * Sets the number of pages in the book.
     *
     * @param pageCount The number of pages to set. Ensures the page count is positive.
     */
    public void setPageCount(int pageCount) {
        if (pageCount > 0)
            this.pageCount = pageCount;
    }

    /**
     * Provides a summary of the book's details.
     *
     * @return A string summarizing the book's details.
     */
    @Override
    public String summary() {
        return "This is a: " + mediaType + ", " +
                "ID Number: " + getId() + ", " +
                "The author is: " + author + ", " +
                "The title is: " + getTitle() + ", " +
                "The book was published in: " + year + ", " +
                "This book is " + pageCount + " pages long.";
    }
}
