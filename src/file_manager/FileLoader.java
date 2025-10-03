package file_manager;

import media.*;
import java.io.*;
import java.util.ArrayList;

/**
 * Utility class for loading media items from files.
 */
public class FileLoader {

    //Note that this method is currently unused but may be useful for future features.
    /**
     * Loads media items from a text file.
     *
     * @param fileNameText the name of the text file to load from
     * @return a list of media items loaded from the file
     */
    public static ArrayList<MediaItem> loadTextFile(String fileNameText) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileNameText))) {

            String line;
            ArrayList<MediaItem> allMediaItemsLoaded = new ArrayList<>();

            // Read each line from the file
            while ((line = bufferedReader.readLine()) != null) {

                // Split the line into parts based on the delimiter
                String[] parts = line.split(", ");

                // Determine the media type and create the corresponding MediaItem object
                MediaType mediaType = MediaType.valueOf(parts[0]);

                switch (mediaType) {
                    case BOOK:
                        MediaItem loadedBook = new Book(Integer.parseInt(parts[1]),
                                parts[3],
                                parts[2],
                                Integer.parseInt(parts[4]),
                                Integer.parseInt(parts[5]));
                        allMediaItemsLoaded.add(loadedBook);
                        break;

                    case ALBUM:
                        MediaItem loadedAlbum = new Album(Integer.parseInt(parts[1]),
                                parts[2],
                                parts[3],
                                Integer.parseInt(parts[4]),
                                Integer.parseInt(parts[5]));
                        allMediaItemsLoaded.add(loadedAlbum);
                        break;

                    case MOVIE:
                        MediaItem loadedMovie = new Movie(Integer.parseInt(parts[1]),
                                parts[3],
                                parts[2],
                                Integer.parseInt(parts[4]),
                                Integer.parseInt(parts[5]));
                        allMediaItemsLoaded.add(loadedMovie);
                        break;
                }
            }

            // Return the list of loaded media items
            return allMediaItemsLoaded;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Loads media items from a binary file.
     *
     * @param fileNameBin the name of the binary file to load from
     * @return a list of media items loaded from the file
     * @throws IOException if an I/O error occurs
     */
    public static ArrayList<MediaItem> loadBinaryFile(String fileNameBin) throws IOException {
        try (ObjectInputStream objectInputStream = new ObjectInputStream
                (new FileInputStream(fileNameBin))) {
            ArrayList<MediaItem> loadedMedia;
            // Deserialize the list of media items from the binary file
            loadedMedia = (ArrayList<MediaItem>) objectInputStream.readObject();
            return loadedMedia;

        }

        catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
