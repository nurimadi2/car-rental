package ch.juventus.car_rental.model;

public class Car {


    /*
      id: integer
  price: double
  brand: string
  model: string
  gear: automatic | manual
  ps: integer
  engine: electro | gasoline | hybrid
  year: integer
  seats: integer
     */

    private int id;
    private double price;
    private String brand;
    private String model;
    private Gear gear;
    private int ps;
    private Engine engine;
    private int year;
    private int seats;

    public Car(int id,  double price, String brand, String model, Gear gear, int ps, Engine engine, int year, int seats)
    {

        this.id = id;
        this.price = price;
        this.brand = brand;
        this.model = model;
        this.gear = gear;
        this.ps = ps;
        this.engine = engine;
        this.year = year;
        this.seats = seats;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Gear getGear() {
        return gear;
    }

    public void setGear(Gear gear) {
        this.gear = gear;
    }

    public int getPs() {
        return ps;
    }

    public void setPs(int ps) {
        this.ps = ps;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }
}
