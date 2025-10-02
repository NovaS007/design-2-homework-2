package application;

import file_manager.FileLoader;
import file_manager.FileSaver;

import media.Album;
import media.Book;
import media.MediaItem;
import media.Movie;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class MediaManager {
    public static void main(String[] args) {

        final int LIST_MEDIA = 1;
        final int ADD_MEDIA = 2;
        final int SAVE_CSV = 3;
        final int EXPORT_BIN = 4;

        int choice;
        int idNumber;

        boolean continueProgram = true;

        Scanner sc = new Scanner(System.in);
        ArrayList<MediaItem> mediaCatalog = new ArrayList<>();


        try {
            System.out.println("Enter the bin file name of the catalog you would like to load the catalog");
            String fileNameBin = sc.nextLine() + ".bin";
            mediaCatalog = FileLoader.loadBinaryFile(fileNameBin);
            idNumber = mediaCatalog.getLast().getId() + 1;
        }

        catch (IOException ioException) {
            System.out.println("No such file was found. Starting a new catalog.");
            idNumber = 1;
        }

        while (continueProgram) {

            System.out.println("Welcome to Media Manager! \n");
            System.out.println("========================= \n");
            System.out.println("Please select an option below:");
            System.out.println("1. List all media items");
            System.out.println("2. Add a new media item");
            System.out.println("3. Save catalog to CSV file");
            System.out.println("4. Export catalog to BIN file");

            choice = sc.nextInt();


            switch (choice) {

                case (LIST_MEDIA):
                    for (MediaItem item : mediaCatalog) {
                        System.out.println(item.summary());
                    }
                    break;

                case (ADD_MEDIA):

                    final int BOOK = 1;
                    final int MOVIE = 2;
                    final int ALBUM = 3;

                    int mediaTypeChoice = 0;

                    while (mediaTypeChoice < 1 || mediaTypeChoice > 3) {

                        System.out.println("What type of media would you like to add?");
                        System.out.println("1. Book");
                        System.out.println("2. Movie");
                        System.out.println("3. Album");

                        mediaTypeChoice = sc.nextInt();

                        switch (mediaTypeChoice) {
                            case (BOOK):
                                System.out.println("What is the title of the book?");
                                String title = sc.nextLine();
                                sc.nextLine();

                                System.out.println("Who is the author of the book?");
                                String author = sc.nextLine();
                                sc.nextLine();

                                System.out.println("What year was the book published?");
                                int year = sc.nextInt();
                                sc.nextLine();

                                System.out.println("How many pages does the book have?");
                                int pageCount = sc.nextInt();
                                sc.nextLine();

                                idNumber++;
                                MediaItem newBook = new Book(idNumber, title, author, year, pageCount);
                                mediaCatalog.add(newBook);
                                break;

                            case (MOVIE):
                                System.out.println("What is the title of the movie?");
                                String movieTitle = sc.nextLine();
                                sc.nextLine();

                                System.out.println("Who is the director of the movie?");
                                String director = sc.nextLine();
                                sc.nextLine();

                                System.out.println("What year was the movie released?");
                                int movieYear = sc.nextInt();
                                sc.nextLine();

                                System.out.println("What is the runtime of the movie in minutes?");
                                int runtime = sc.nextInt();
                                sc.nextLine();

                                idNumber++;
                                MediaItem newMovie = new Movie(idNumber, movieTitle, director, movieYear, runtime);
                                mediaCatalog.add(newMovie);
                                break;

                            case (ALBUM):
                                System.out.println("What is the title of the album?");
                                String albumTitle = sc.nextLine();
                                sc.nextLine();

                                System.out.println("Who is the artist of the album?");
                                String artist = sc.nextLine();
                                sc.nextLine();

                                System.out.println("What year was the album released?");
                                int albumYear = sc.nextInt();
                                sc.nextLine();

                                System.out.println("How many tracks are on the album?");
                                int trackCount = sc.nextInt();
                                sc.nextLine();

                                idNumber++;
                                MediaItem newAlbum = new Album(idNumber, artist, albumTitle, albumYear, trackCount);
                                mediaCatalog.add(newAlbum);
                                break;

                            default:
                                System.out.println("Invalid choice. Please select a valid option. \n");
                                break;

                        }

                    }

                    break;


                case (SAVE_CSV):
                    System.out.println("Enter the fileNameCSV to save the catalog (without the .csv extension):");
                    String filenameCSV = sc.nextLine() + ".csv";
                    sc.nextLine();

                    FileSaver.saveFileAsText(filenameCSV, mediaCatalog);
                    break;

                case (EXPORT_BIN):
                    System.out.println("Enter the fileNameCSV to export the catalog (without the .bin extension):");
                    String filenameBin = sc.nextLine() + ".bin";
                    sc.nextLine();

                    FileSaver.saveFileAsBinary(filenameBin, mediaCatalog);
                    break;

                default:
                    System.out.println("Invalid choice. Please select a valid option. \n");

                    sc.nextLine();
                    System.out.println("Would you like to continue using the program? (yes/no)");
                    String exitChoice = sc.nextLine();

                    if (exitChoice.equalsIgnoreCase("yes")) {
                        sc.nextLine();
                    }

                    else {
                        System.out.println("Thank you for using Media Manager! Goodbye.");
                        sc.close();
                        continueProgram = false;
                    }
            }
        }
    }
}