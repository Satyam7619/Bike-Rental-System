package BikeRentalSystem;

public class Bike {
    private int bikeId;
    private String model;
    private String registrationNo;
    private double rentPerHour;
    private boolean available;

    public Bike(int bikeId, String model, String registrationNo, double rentPerHour) {
        this.bikeId = bikeId;
        this.model = model;
        this.registrationNo = registrationNo;
        this.rentPerHour = rentPerHour;
        this.available = true; // default: available when added
    }

    public int getBikeId() { return bikeId; }
    public String getModel() { return model; }
    public String getRegistrationNo() { return registrationNo; }
    public double getRentPerHour() { return rentPerHour; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        String status = available ? "Available" : "Rented";
        return bikeId + " | " + model + " | Reg: " + registrationNo +
               " | Rent/hr: Rs." + rentPerHour + " | " + status;
    }
}

