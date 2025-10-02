package application;

import file_manager.*;
import media.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class MediaManager {
    public static void main(String[] args) {

        final int LIST_MEDIA = 1;
        final int ADD_MEDIA = 2;
        final int SAVE_CSV = 3;
        final int EXPORT_BIN = 4;
        final int EXIT = 5;

        int choice;
        int idNumber;

        boolean continueProgram = true;

        String fileName;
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
            System.out.println("=========================");
            System.out.println("Please select an option below:");
            System.out.println("1. List all media items");
            System.out.println("2. Add a new media item");
            System.out.println("3. Save catalog to CSV file");
            System.out.println("4. Export catalog to BIN file");
            System.out.println("5. Exit program");
            System.out.println("========================= \n");
            System.out.print("Enter your choice (1-5): ");

            choice = sc.nextInt();
            sc.nextLine();


            switch (choice) {

                case (LIST_MEDIA):

                    if (mediaCatalog.isEmpty()) {
                        System.out.println("The media catalog is currently empty. Please add some media items first. \n");
                    }

                    else{
                        for (MediaItem item : mediaCatalog) {
                            System.out.println(item.summary());
                        }
                    }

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
                        sc.nextLine();

                        switch (mediaTypeChoice) {
                            case (BOOK):
                                System.out.println("What is the title of the book?");
                                String title = sc.nextLine();

                                System.out.println("Who is the author of the book?");
                                String author = sc.nextLine();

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

                                System.out.println("Who is the director of the movie?");
                                String director = sc.nextLine();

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

                                System.out.println("Who is the artist of the album?");
                                String artist = sc.nextLine();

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
                    System.out.println("Enter the file name (without the .csv extension): ");
                    fileName = sc.nextLine() + ".csv";

                    FileSaver.saveFileAsText(fileName, mediaCatalog);
                    break;

                case (EXPORT_BIN):
                    System.out.println("Enter the file name (without the .bin extension): ");
                    fileName = sc.nextLine() + ".bin";

                    FileSaver.saveFileAsBinary(fileName, mediaCatalog);
                    break;

                case (EXIT):
                    System.out.println("Would you like to save your catalog before exiting? (yes/no)");
                    String saveChoice = sc.nextLine();

                    if (saveChoice.equalsIgnoreCase("yes")){
                        System.out.println("Enter the file name you would like to save this catalog as (without the extension):");
                        fileName = sc.nextLine();

                        String filenameBinExit = fileName + ".bin";
                        String filenameCSVExit = fileName + ".csv";

                        FileSaver.saveFileAsBinary(filenameBinExit, mediaCatalog);
                        FileSaver.saveFileAsText(filenameCSVExit, mediaCatalog);
                    }

                    System.out.println("Thank you for using Media Manager! Goodbye.");
                    sc.close();
                    continueProgram = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please select a valid option. \n");
            }
        }
    }
}