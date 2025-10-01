package file_manager;

import media.*;

import java.io.*;
import java.util.ArrayList;

public class FileLoader {

    public ArrayList<MediaItem> loadTextFile(String fileNameText) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileNameText))) {

            String line;
            ArrayList<MediaItem> allMediaItemsLoaded = new ArrayList<>();

            while ((line = bufferedReader.readLine()) != null) {

                String[] parts = line.split(", ");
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

            return allMediaItemsLoaded;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<MediaItem> loadBinaryFile(String fileNameBin) {
        try (ObjectInputStream objectInputStream = new ObjectInputStream
                (new FileInputStream(fileNameBin))) {
            ArrayList<MediaItem> loadedMovies = new ArrayList<>();

            while (objectInputStream != null) {
                MediaItem mediaItem = (MediaItem) objectInputStream.readObject();
                loadedMovies.add(mediaItem);
            }


            return loadedMovies;
        }

        catch (FileNotFoundException fileNotFoundException) {
            throw new RuntimeException(fileNotFoundException);
        }

        catch (IOException ioException) {
            throw new RuntimeException(ioException);
        }

        catch (ClassNotFoundException classNotFoundException) {
            throw new RuntimeException(classNotFoundException);
        }
    }
}
