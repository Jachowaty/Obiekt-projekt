import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;


public class VehicleController {
    private String line;

    public void readData(){
        try {
            Scanner scanner = new Scanner(new File("dane.txt"));

            while (scanner.hasNextLine()){
                line = scanner.nextLine();
                System.out.printf(line + System.lineSeparator());
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File not found");

        }
    }

    public void writeData(Vehicle vehicle) {
        try {
            FileWriter writer = new FileWriter("dane.txt", true);

            writer.write(
                    vehicle.Registration + ":" +
                            vehicle.Brand + ":" +
                            vehicle.Model + ":" +
                            vehicle.Year + ":" +
                            vehicle.Mileage + ":" +
                            vehicle.Avaliability + ";" + System.lineSeparator()
            );

            writer.close();
        }
        catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
