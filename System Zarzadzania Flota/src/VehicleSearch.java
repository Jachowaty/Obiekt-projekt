import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Pattern;

public class VehicleSearch {

    public void searchData() {
        File file = new File("dane.txt");
        Scanner contentName = new Scanner(System.in);

        System.out.println("Enter the content you are looking for (registration, brand, model, year, mileage, availability), click enter to show all vehicles");
        String search = contentName.nextLine();

        Pattern pattern = Pattern.compile(Pattern.quote(search), Pattern.CASE_INSENSITIVE);

        boolean found = false;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (pattern.matcher(line).find()) {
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
}

//TODO: uhh ten tego zrobic tutaj ze uzytkownik moze wybrac jaka wartosc chce sortowac, np chce sortowac tylko rok a nie licznik i rok gdzie rok
// to np 2009 i na liczniku tez jakims cudem jest 2009 i dostajemy obie te wartosci - zrobie to jutro 08.12.2026