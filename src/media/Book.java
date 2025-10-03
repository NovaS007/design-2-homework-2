package media;

public class Book extends MediaItem {
    private String author;
    private int year;
    private int pageCount;
    private final MediaType mediaType;

    public Book(int id, String title, String author, int year, int pageCount) {
        super(id, title);
        this.author = author;
        this.year = year;
        this.pageCount = pageCount;
        mediaType = MediaType.BOOK;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author != null)
            this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0)
            this.year = year;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        if (pageCount > 0)
            this.pageCount = pageCount;
    }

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
