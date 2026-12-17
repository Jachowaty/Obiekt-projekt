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

    System.out.println("Registration");
        Registration = scanner.nextLine();
    System.out.println("Brand");
        Brand = scanner.nextLine();
    System.out.println("Model");
        Model = scanner.nextLine();
    System.out.println("Year");
        Year = scanner.nextInt();
    System.out.println("Mileage");
        Mileage = scanner.nextInt();
    System.out.println("Availability");
        Avaliability = scanner.nextBoolean();

    VehicleSearch search = new VehicleSearch();
    VehicleController Controller = new VehicleController();
    Vehicle vehicle = new Vehicle(Registration,Brand,Model,Year,Mileage,Avaliability);

    search.searchData();
    Controller.writeData(vehicle);


    vehicle = null;
}
