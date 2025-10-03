package file_manager;

import media.MediaItem;
import java.io.*;
import java.util.ArrayList;

/**
 * Utility class for saving media items to files.
 */
public class FileSaver {

    /**
     * Saves a list of media items to a text file.
     *
     * @param textFileName the name of the text file to save to
     * @param mediaItems   the list of media items to save
     */
    public static void saveFileAsText(String textFileName, ArrayList<MediaItem>mediaItems) {

        // Using try-with-resources to ensure the PrintWriter is closed properly
        try(PrintWriter printWriter = new PrintWriter(new BufferedWriter(new java.io.FileWriter(textFileName)))){
            // Writing each media item's summary to the file followed by a newline for easy reading
            for (MediaItem item : mediaItems) {
                printWriter.write(item.summary() + "\n");
            }
        }

        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Saves a list of media items to a binary file.
     *
     * @param binFileName the name of the binary file to save to
     * @param mediaItems  the list of media items to save
     */
    public static void saveFileAsBinary(String binFileName, ArrayList<MediaItem>mediaItems) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(binFileName))) {
            // Serializing the entire list of media items to the binary file
            objectOutputStream.writeObject(mediaItems);
            }

        catch (IOException e) {
            throw new RuntimeException(e);

        }
    }
}
