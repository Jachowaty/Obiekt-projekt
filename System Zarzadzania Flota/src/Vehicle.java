

public class Vehicle {
    String Registration;
    String Brand;
    String Model;
    int Year;
    int Mileage;
    boolean Avaliability;

    public Vehicle(String registration, String brand, String model, int year, int mileage, boolean avaliability){
        this.Registration = registration;
        this.Brand = brand;
        this.Model = model;
        this.Year = year;
        this.Mileage = mileage;
        this.Avaliability = avaliability;
    }

    public void FindVehicle() {
        VehicleController Controller1 = new VehicleController();
        Controller1.readData();
    }


}
