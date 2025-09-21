public class Car {
    private int id;
    private String model;
    private int year;
    private double price;
    private String number;

    public Car(int id, String model, int year, double price, String number){
        this.id = id;
        this.model = model;
        this.year = year;
        this.price = price;
        this.number = number;
    }

    public int getID(){
        return id;
    }

    public void setID(int id){
        this.id = id;
    }

    public String getModel(){
        return model;
    }

    public void setModel(String model){
        this.model = model;
    }

    public int getYear(){
        return year;
    }

    public void setYear(int year){
        this.year = year;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public String getNumber(){
        return number;
    }
    public void setNumber(String number){
        this.number = number;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Model: " + model +
                ", Year: " + year +
                ", Price: " + price +
                ", Number: " + number;
    }

}
