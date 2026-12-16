import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Pattern;

public class VehicleSearch {

    public void searchForSpecificCarModule(int column, String value){
        File file = new File("dane.txt");
        boolean found = false;

        Pattern pattern = Pattern.compile(Pattern.quote(value), Pattern.CASE_INSENSITIVE);

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.replace(";", "").split(":", -1);

                if (column == -1 || (column < parts.length && pattern.matcher(parts[column].trim()).matches())) {
                    System.out.println("Found: " + line);
                    found = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Cannot read file " + file.getAbsolutePath());
        }

        if (!found) {
            System.out.println("Nothing found");
        }
    }

    public void searchData() {

        Scanner contentName = new Scanner(System.in);
        System.out.println("Enter the content you are looking for (registration, brand, model, year, mileage, availability), click enter to show all vehicles");
        String search = contentName.nextLine().trim().toLowerCase();

        int column;
        switch (search){
            case "" : column = -1;
                break;
            case "registration" : column  = 0;
                break;
            case "brand" : column = 1;
                break;
            case "model" : column = 2;
                break;
            case "year" : column = 3;
                break;
            case "mileage" : column = 4;
                break;
            case "availability" : column = 5;
                break;
            default:
                System.out.println("Unknown field: " + search);
                return;
        }

        String value = "";
        if(column != -1){
            System.out.println("Enter " + search + ":");
            value = contentName.nextLine().trim();
        }
        searchForSpecificCarModule(column, value);
    }
}

//TODO: uhh ten tego zrobic tutaj ze uzytkownik moze wybrac jaka wartosc chce sortowac, np chce sortowac tylko rok a nie licznik i rok gdzie rok
// to np 2009 i na liczniku tez jakims cudem jest 2009 i dostajemy obie te wartosci - zrobie to jutro 08.12.2026