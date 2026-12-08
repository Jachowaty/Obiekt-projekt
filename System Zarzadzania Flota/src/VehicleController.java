import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class VehicleController {
    private String line;

    public void readData(){
        try {
            Scanner scanner = new Scanner(new File("dane.txt"));

            while (scanner.hasNextLine()){
                line = scanner.nextLine();
                System.out.printf(line);
            }
        }
        catch (FileNotFoundException e){
            System.out.println("file not found");

        }
    }
}
