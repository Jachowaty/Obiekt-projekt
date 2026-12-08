import java.util.Scanner;

void main() {
    System.out.println("SZF");
    Scanner scanner = new Scanner(System.in);

    String Registration;
    String Brand;
    String Model;
    int Year;
    int Mileage;
    boolean Avaliability;

    System.out.println("Rejestracja");
        Registration = scanner.nextLine();
    System.out.println("Marka");
        Brand = scanner.nextLine();
    System.out.println("Model");
        Model = scanner.nextLine();
    System.out.println("Rok");
        Year = scanner.nextInt();
    System.out.println("Licznik");
        Mileage = scanner.nextInt();
    System.out.println("Dostepnosc");
        Avaliability = scanner.nextBoolean();

    VehicleSearch search = new VehicleSearch();
    VehicleController Controller = new VehicleController();
    Vehicle vehicle = new Vehicle(Registration,Brand,Model,Year,Mileage,Avaliability);

    search.searchData();
    Controller.writeData(vehicle);


    vehicle = null;
}
//TODO ZMIENIC NAZWE PLIKU NA DATA.TXT w dokumentacji oraz w plikach