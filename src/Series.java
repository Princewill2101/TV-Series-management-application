import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private final ArrayList<SeriesModel> seriesList;
    private final Scanner scanner;
    
    public Series() {
        seriesList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    public void captureSeries() {
        System.out.println("\n--- Capture New TV Series ---");
        
        System.out.print("Enter Series ID: ");
        String seriesId = scanner.nextLine();
        
        System.out.print("Enter Series Name: ");
        String seriesName = scanner.nextLine();
        
        String seriesAge;
        while (true) {
            System.out.print("Enter Age Restriction (2-18): ");
            seriesAge = scanner.nextLine();
            
            if (isValidAgeRestriction(seriesAge)) {
                break;
            } else {
                System.out.println("Invalid age restriction! Please enter a number between 2 and 18.");
            }
        }
        
        System.out.print("Enter Number of Episodes: ");
        String seriesNumberOfEpisodes = scanner.nextLine();
        
        SeriesModel newSeries = new SeriesModel(seriesId, seriesName, seriesAge, seriesNumberOfEpisodes);
        seriesList.add(newSeries);
        
        System.out.println("Series details have been successfully saved!");
    }
    
    public boolean isValidAgeRestriction(String age) {
        try {
            int ageValue = Integer.parseInt(age);
            return ageValue >= 2 && ageValue <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public SeriesModel searchSeries(String seriesId) {
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(seriesId)) {
                return series;
            }
        }
        return null;
    }
    
    public void searchSeries() {
        System.out.println("\n--- Search for TV Series ---");
        System.out.print("Enter Series ID to search: ");
        String seriesId = scanner.nextLine();
        
        SeriesModel foundSeries = searchSeries(seriesId);
        
        if (foundSeries != null) {
            System.out.println("Series found:");
            System.out.println("ID: " + foundSeries.seriesId);
            System.out.println("Name: " + foundSeries.seriesName);
            System.out.println("Age Restriction: " + foundSeries.seriesAge);
            System.out.println("Number of Episodes: " + foundSeries.seriesNumberOfEpisodes);
        } else {
            System.out.println("No series data could be found for ID: " + seriesId);
        }
    }
    
    public boolean updateSeries(String seriesId) {
        SeriesModel seriesToUpdate = searchSeries(seriesId);
        if (seriesToUpdate != null) {
            System.out.println("Current details:");
            System.out.println("ID: " + seriesToUpdate.seriesId);
            System.out.println("Name: " + seriesToUpdate.seriesName);
            System.out.println("Age Restriction: " + seriesToUpdate.seriesAge);
            System.out.println("Number of Episodes: " + seriesToUpdate.seriesNumberOfEpisodes);
            
            System.out.println("\nEnter new details:");
            
            System.out.print("New Series Name: ");
            String newName = scanner.nextLine();
            if (!newName.isEmpty()) {
                seriesToUpdate.seriesName = newName;
            }
            
            String newAge;
            while (true) {
                System.out.print("New Age Restriction (2-18): ");
                newAge = scanner.nextLine();
                
                if (newAge.isEmpty()) {
                    break; // Keep current value
                }
                
                if (isValidAgeRestriction(newAge)) {
                    seriesToUpdate.seriesAge = newAge;
                    break;
                } else {
                    System.out.println("Invalid age restriction! Please enter a number between 2 and 18.");
                }
            }
            
            System.out.print("New Number of Episodes: ");
            String newEpisodes = scanner.nextLine();
            if (!newEpisodes.isEmpty()) {
                seriesToUpdate.seriesNumberOfEpisodes = newEpisodes;
            }
            
            return true;
        }
        return false;
    }
    
    public boolean deleteSeries(String seriesId) {
        SeriesModel seriesToDelete = searchSeries(seriesId);
        if (seriesToDelete != null) {
            seriesList.remove(seriesToDelete);
            return true;
        }
        return false;
    }
    
    public void deleteSeries() {
        System.out.println("\n--- Delete TV Series ---");
        System.out.print("Enter Series ID to delete: ");
        String seriesId = scanner.nextLine();
        
        SeriesModel foundSeries = searchSeries(seriesId);
        
        if (foundSeries != null) {
            System.out.println("Series found:");
            System.out.println("ID: " + foundSeries.seriesId);
            System.out.println("Name: " + foundSeries.seriesName);
            System.out.println("Age Restriction: " + foundSeries.seriesAge);
            System.out.println("Number of Episodes: " + foundSeries.seriesNumberOfEpisodes);
            
            System.out.print("Are you sure you want to delete this series? (yes/no): ");
            String confirmation = scanner.nextLine();
            
            if (confirmation.equalsIgnoreCase("yes")) {
                if (deleteSeries(seriesId)) {
                    System.out.println("Series deleted successfully!");
                } else {
                    System.out.println("Error deleting series.");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("No series found with ID: " + seriesId);
        }
    }
    
    public void seriesReport() {
        System.out.println("\n--- TV Series Report ---");
        
        if (seriesList.isEmpty()) {
            System.out.println("No series data available.");
            return;
        }
        
        System.out.println("Total series: " + seriesList.size());
        System.out.println("----------------------------------------");
        
        for (SeriesModel series : seriesList) {
            System.out.println("ID: " + series.seriesId);
            System.out.println("Name: " + series.seriesName);
            System.out.println("Age Restriction: " + series.seriesAge);
            System.out.println("Episodes: " + series.seriesNumberOfEpisodes);
            System.out.println("----------------------------------------");
        }
    }
    
    public void exitSeriesApplication() {
        try (scanner) {
            System.out.println("Exiting TV Series Management Application. Goodbye!");
        }
        System.exit(0);
    }
    
    public void displayMenu() {
        System.out.println("\n=== TV Series Management Application ===");
        System.out.println("1. Capture a new TV series");
        System.out.println("2. Search for a TV series");
        System.out.println("3. Update a TV series");
        System.out.println("4. Delete a TV series");
        System.out.println("5. View series report");
        System.out.println("6. Exit");
        System.out.print("Please select an option (1-6): ");
    }
    
    public void runApplication() {
        while (true) {
            displayMenu();
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1" -> captureSeries();
                case "2" -> searchSeries();
                case "3" -> {
                    System.out.println("\n--- Update TV Series ---");
                    System.out.print("Enter Series ID to update: ");
                    String updateId = scanner.nextLine();
                    if (updateSeries(updateId)) {
                        System.out.println("Series updated successfully!");
                    } else {
                        System.out.println("Series not found!");
                    }
                }
                case "4" -> deleteSeries();
                case "5" -> seriesReport();
                case "6" -> exitSeriesApplication();
                default -> System.out.println("Invalid option! Please select a valid option (1-6).");
            }
        }
    }
    
    // Getter for unit testing
    public ArrayList<SeriesModel> getSeriesList() {
        return seriesList;
    }
}