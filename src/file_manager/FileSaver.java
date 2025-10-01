package file_manager;

import media.MediaItem;

import java.io.*;
import java.util.ArrayList;

public class FileSaver {
    public static void saveFileAsText(String textFileName, ArrayList<MediaItem>mediaItems) {
        try(PrintWriter printWriter = new PrintWriter(new BufferedWriter(new java.io.FileWriter(textFileName)))){
            for (MediaItem item : mediaItems) {
                printWriter.write(item.summary() + "\n");
            }
        }

        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void saveFileAsBinary(String binFileName, ArrayList<MediaItem>mediaItems) {
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(binFileName))) {
            for (MediaItem item : mediaItems) {
                objectOutputStream.writeObject(item);
            }

        }

        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
