/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvstreamingservice;
import java.util.ArrayList;
import java.util.Scanner;
/**
 * Reference List:
 * Ferrel, Java Textbook
 * 
 * @author lab_services_student
 */

public class Series {
    private ArrayList<SeriesModel> seriesList;
    private Scanner scanner;
    
    public Series() {
        seriesList = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    public void startApplication() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*****************************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        String input = scanner.nextLine();
        if (input.equals("1")) {
            displayMenu();
        } else {
            exitSeriesApplication();
        }
    }
    //Main Menu
    private void displayMenu() {
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    captureSeries();
                    break;
                case "2":
                    searchSeries();
                    break;
                case "3":
                    updateSeries();
                    break;
                case "4":
                    deleteSeries();
                    break;
                case "5":
                    seriesReport();
                    break;
                case "6":
                    exitSeriesApplication();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
            String continueChoice = scanner.nextLine();
            if (!continueChoice.equals("1")) {
                exitSeriesApplication();
                break;
            }
        }
    }
    
    public void captureSeries() {
        System.out.println("\nCAPTURE A NEW SERIES");
        System.out.println("***********");
        
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        String age = "";
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            try {
                int ageValue = Integer.parseInt(age);
                if (ageValue >= 2 && ageValue <= 18) {
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }
        
        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();
        
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        
        System.out.println("Series processed successfully!!!");
    }
    
    public void searchSeries() {
        System.out.print("\nEnter the series id to search: ");
        String searchId = scanner.nextLine();
        
        boolean found = false;
        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equals(searchId)) {
                System.out.println("---");
                System.out.println("SERIES ID: " + series.getSeriesId());
                System.out.println("SERIES NAME: " + series.getSeriesName());
                System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
                System.out.println("SERIES NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
                System.out.println("---");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("---");
            System.out.println("Series with Series Id: " + searchId + " was not found!");
            System.out.println("---");
        }
    }
    
    public void updateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String updateId = scanner.nextLine();
        
        SeriesModel foundSeries = null;
        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equals(updateId)) {
                foundSeries = series;
                break;
            }
        }
        
        if (foundSeries == null) {
            System.out.println("Series with ID " + updateId + " not found!");
        }
        
        System.out.print("Enter the series name: ");
        foundSeries.setSeriesName(scanner.nextLine());
        
        String age = "";
        while (true) {
            System.out.print("Enter the age restriction: ");
            age = scanner.nextLine();
            
            try {
                int ageValue = Integer.parseInt(age);
                if (ageValue >= 2 && ageValue <= 18) {
                    foundSeries.setSeriesAge(age);
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                    System.out.print("Please re-enter the series age >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            }
        }
        
        System.out.print("Enter the number of episodes: ");
        foundSeries.setSeriesNumberOfEpisodes(scanner.nextLine());
        
        System.out.println("Series updated successfully!");
    }
    
    public void deleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        SeriesModel foundSeries = null;
        for (SeriesModel series : seriesList) {
            if (series.getSeriesId().equals(deleteId)) {
                foundSeries = series;
                break;
            }
        }
        
        if (foundSeries == null) {
            System.out.println("Series with ID " + deleteId + " not found!");
        }
        
        System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("y")) {
            seriesList.remove(foundSeries);
            System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available in the system!");
        }
        
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            System.out.println("Series " + (i + 1));
            System.out.println("---");
            System.out.println("SERIES ID: " + series.getSeriesId());
            System.out.println("SERIES NAME: " + series.getSeriesName());
            System.out.println("SERIES AGE RESTRICTION: " + series.getSeriesAge());
            System.out.println("NUMBER OF EPISODES: " + series.getSeriesNumberOfEpisodes());
            System.out.println("---");
        }
    }
    
    public void exitSeriesApplication() {
        System.out.println("Thank you for using the Series Management Application. Goodbye!");
        scanner.close();
        System.exit(0);
    }
}

