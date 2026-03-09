public class Vehiculo {
    
    
    //atributos;
    private String marca;
    private String model;
    private int year;
    private double price;
    static int totalVehiculos = 0;


    //constructor vacio;
    public Vehiculo(){        
    }
    //constructor con parametros;
    public Vehiculo(String marca, String model, int year, double price){
        this.marca=marca;
        this.model=model;
        this.year=year;
        this.price=price;

        totalVehiculos++;
    }
    //metodos;
    public void mostrarInfo(){
        System.out.println("Marca "+this.marca);
        System.out.println("Model "+this.model);
        System.out.println("Año "+this.year);
        System.out.println("Precio "+this.price);

    }

    public void encender(){
        System.out.println("El vehiculo "+this.marca+" ha sido encendido");
    }

    public void aplicarDescuento(){
        price=price * 0.10;
        System.out.println("Descuento del 10%: "+price);
    }
    
    //sets;
    public void setMarca(String marca){
        this.marca=marca;
    }

    public void setModel(String model){
        this.model=model;
    }
    public void setYear(int year){
        this.year=year;
    }
    public void setPrice(double price){
        this.price=price;
    }
    
    //gets;
    public String getMarca(){
        return this.marca;
    }
    public String getModel(){
        return this.model;
    }
    public int getYear(){
        return this.year;
    }
    public double getPrice(){
        return this.price;
    }

    
}
